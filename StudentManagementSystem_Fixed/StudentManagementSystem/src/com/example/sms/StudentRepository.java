package com.example.sms;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * File-based persistence. Records are stored in a serialized local data file.
 */
public class StudentRepository {
    private final Path dataFile;

    public StudentRepository() {
        String home = System.getProperty("user.home");
        Path folder = Paths.get(home, ".student-management-system");
        this.dataFile = folder.resolve("students.dat");
    }

    @SuppressWarnings("unchecked")
    public List<Student> findAll() throws IOException {
        if (!Files.exists(dataFile)) return new ArrayList<>();
        try (ObjectInputStream input = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(dataFile)))) {
            Object value = input.readObject();
            return new ArrayList<>((List<Student>) value);
        } catch (ClassNotFoundException | ClassCastException ex) {
            throw new IOException("The student data file is not readable.", ex);
        } catch (EOFException ex) {
            return new ArrayList<>();
        }
    }

    public void saveAll(List<Student> students) throws IOException {
        Files.createDirectories(dataFile.getParent());
        Path temp = dataFile.resolveSibling("students.tmp");
        try (ObjectOutputStream output = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(temp)))) {
            output.writeObject(new ArrayList<>(students));
        }
        try {
            Files.move(temp, dataFile, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(temp, dataFile, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public Path getDataFile() { return dataFile; }
}

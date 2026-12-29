package org.example;

import java.io.File;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Stream;

public class FileManager {
    public void listFilesInDirectory(String directory){
        Stream.of(Objects.requireNonNull(new File(directory).listFiles()))
                .filter(File::isFile)
                .map(File::getName)
                .forEach(System.out::println);
    }

    public void listDirectoriesInDirectory(String directory){
        Stream.of(Objects.requireNonNull(new File(directory).listFiles()))
                .filter(File::isDirectory)
                .map(File::getName)
                .forEach(System.out::println);
    }

    public void listAllInDirectory(String directory){
        Stream.of(Objects.requireNonNull(new File(directory).listFiles()))
                .map(File::getName)
                .forEach(System.out::println);
    }

    public void sortAllInDirectory(String directory){
        Stream.of(Objects.requireNonNull(new File(directory).listFiles()))
                .sorted(Comparator.comparing(File::length))
                .forEach(file -> {
                    System.out.println(file.length());
                    System.out.println(file.getName()+"\n");
                });
    }
}

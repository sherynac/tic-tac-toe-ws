package com.svi.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class RecordFiles {

    private static final String RECORD_SUFFIX = ".txt";

    private RecordFiles() {
    }

    public static List<Path> list(Path directory) {
        if (!Files.isDirectory(directory)) {
            return Collections.emptyList();
        }

        try (Stream<Path> files = Files.list(directory)) {
            return files
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(RECORD_SUFFIX))
                    .collect(Collectors.toList());
        } catch (NoSuchFileException e) {
            return Collections.emptyList();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to list records directory: " + directory, e);
        }
    }

    public static String firstNonEmptyLine(Path file) {
        try (Stream<String> lines = Files.lines(file)) {
            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .findFirst()
                    .orElse(null);
        } catch (NoSuchFileException e) {
            return null;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read record file: " + file, e);
        }
    }

    public static String id(Path file) {
        String fileName = file.getFileName().toString();
        return fileName.substring(0, fileName.length() - RECORD_SUFFIX.length());
    }
}

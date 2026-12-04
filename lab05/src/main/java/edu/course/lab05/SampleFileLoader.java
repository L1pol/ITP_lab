package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public final class SampleFileLoader {
  public LoadResult load(Path path) {
    List<String> lines;
    try {
      lines = Files.readAllLines(path, StandardCharsets.UTF_8);
    } catch (IOException error) {
      throw new DataLoadingException("Cannot read " + path, error);
    }
    if (lines.isEmpty() || !lines.get(0).equals("id;label;source;featureCount;status"))
      throw new IllegalArgumentException("Invalid header");
    List<DataSample> samples = new ArrayList<>();
    List<ValidationError> errors = new ArrayList<>();
    for (int i = 1; i < lines.size(); i++) {
      String line = lines.get(i);
      if (line.isBlank()) continue;
      String[] fields = line.split(";", -1);
      if (fields.length != 5) {
        errors.add(new ValidationError(i + 1, "row", "Expected five fields"));
        continue;
      }
      try {
        samples.add(
            new DataSample(
                fields[0],
                fields[1],
                fields[2],
                Integer.parseInt(fields[3]),
                SampleStatus.valueOf(fields[4])));
      } catch (NumberFormatException error) {
        errors.add(new ValidationError(i + 1, "featureCount", error.getMessage()));
      } catch (IllegalArgumentException error) {
        errors.add(new ValidationError(i + 1, "row", error.getMessage()));
      }
    }
    return new LoadResult(samples, errors);
  }
}

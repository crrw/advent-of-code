package org.crrw.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Input {

  private Input() {};

  /**
   * Reads a text file and returns every line as a list of strings.
   * For example if the text is:
   * hello
   * world
   *
   * then calling {@code List<String> l = Input.readLines("sample.txt");}
   *
   * would return {@code ["hello", "world"]}
   */

  public static List<String> readLines(String path) {
    try {

      return Files.readAllLines(Path.of(path));

    } catch (Exception ex) {

      throw new RuntimeException("failed to read file", ex);
    }
  }

  /**
   * Reads a file and turns every line into an integer.
   * For example if the text is:
   * 1
   * 23
   * 1337
   *
   * then calling {@code List<Integer> nums = Input.readAsInts("sample.txt");}
   * would return {@code [1, 23, 1337]}
   */
  public static List<Integer> readAsInts(String path) {
    return readLines(path).stream().map(Integer::parseInt).toList();
  }

  /**
   * Reads the entire file as one big String.
   * For example if the text is:
   * abc
   * 123
   * xyz
   *
   * then calling {@code String s = Input.readAsText("sample.txt");}
   * would return {@code "abc\n123\nxyz"}
   */
  public static String readAsText(String path) {
    try {
      return Files.readString(Path.of(path));
    }
    catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }

  /**
   * Reeads the file and splits the lines into group separate by blank lines.
   * For example if the text is:
   * a
   * b
   * c
   *
   * d
   * e
   *
   * f
   *
   * calling {@code Inputs.readGroups("sample.txt");}
   * would return {@code 
   *   [
   *     ["a", "b", "c"],
   *     ["d", "e"],
   *     ["f"]
   *   ]
   * }
   */
  public static List<List<String>> readGroups(String path) {
    List<String> lines = readLines(path);
    List<List<String>> groups = new ArrayList<>();
    List<String> current = new ArrayList<>();

    for (String line : lines) {
      if (line.isBlank()) {
        groups.add(current);
        current = new ArrayList<>();
      } else {
        current.add(line);
      }
    }

    if (!current.isEmpty()) {
      groups.add(current);
    }

    return groups;
  }

  /**
   * Same as Inputs.readGroups(String path) but allows for a custom separator
   */
  public static List<List<String>> readGroups(String path, String sep) {
    List<String> lines = readLines(path);
    List<List<String>> groups = new ArrayList<>();
    List<String> current = new ArrayList<>();

    for (String line : lines) {
      if (line.equals(sep)) {
        groups.add(current);
        current = new ArrayList<>();
      } else {
        current.add(line);
      }
    }

    if (!current.isEmpty()) {
      groups.add(current);
    }

    return groups;
  }
}


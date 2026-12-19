package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class DifferTest {

  @Test
  void testGenerate() throws Exception {
    String actual =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    String expected =
        """
                {
                  - follow: false
                    host: hexlet.io
                  - proxy: 123.234.53.22
                  - timeout: 50
                  + timeout: 20
                  + verbose: true
                }""";

    assertEquals(expected, actual);
  }

  @Test
  void testGenerateYaml() throws Exception {
    String actual = Differ.generate("src/test/resources/file1.yml", "src/test/resources/file2.yml");

    String expected =
        """
                {
                  - follow: false
                    host: hexlet.io
                  - proxy: 123.234.53.22
                  - timeout: 50
                  + timeout: 20
                  + verbose: true
                }""";

    assertEquals(expected, actual);
  }

  @Test
  void testStylishJson() throws Exception {
    String expected =
        Files.readString(Path.of("src/test/resources/expected-stylish.txt"))
            .replace("\r\n", "\n")
            .strip();

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.json", "src/test/resources/nested-file2.json");

    assertEquals(expected, actual);
  }

  @Test
  void testStylishYaml() throws Exception {
    String expected =
        Files.readString(Path.of("src/test/resources/expected-stylish.txt"))
            .replace("\r\n", "\n")
            .strip();

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.yml", "src/test/resources/nested-file2.yml");

    assertEquals(expected, actual);
  }

  @Test
  void testPlainJson() throws Exception {
    String expected =
        Files.readString(Path.of("src/test/resources/expected-plain.txt"))
            .replace("\r\n", "\n")
            .strip();

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.json",
            "src/test/resources/nested-file2.json",
            "plain");

    assertEquals(expected, actual);
  }

  @Test
  void testPlainYaml() throws Exception {
    String expected =
        Files.readString(Path.of("src/test/resources/expected-plain.txt"))
            .replace("\r\n", "\n")
            .strip();

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.yml", "src/test/resources/nested-file2.yml", "plain");

    assertEquals(expected, actual);
  }

  @Test
  void testJsonJson() throws Exception {
    String expected = Files.readString(Path.of("src/test/resources/expected-json.json"));

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.json", "src/test/resources/nested-file2.json", "json");

    ObjectMapper mapper = new ObjectMapper();

    assertEquals(mapper.readTree(expected), mapper.readTree(actual));
  }

  @Test
  void testJsonYaml() throws Exception {
    String expected = Files.readString(Path.of("src/test/resources/expected-json.json"));

    String actual =
        Differ.generate(
            "src/test/resources/nested-file1.yml", "src/test/resources/nested-file2.yml", "json");

    ObjectMapper mapper = new ObjectMapper();

    assertEquals(mapper.readTree(expected), mapper.readTree(actual));
  }
}

package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}

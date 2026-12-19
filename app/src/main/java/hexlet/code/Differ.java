package hexlet.code;

import hexlet.code.formatters.Stylish;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class Differ {

  public static String generate(String filePath1, String filePath2) throws IOException {
    Map<String, Object> data1 = parseFile(filePath1);
    Map<String, Object> data2 = parseFile(filePath2);

    var diff = DiffBuilder.build(data1, data2);

    return Stylish.format(diff);
  }

  private static Map<String, Object> parseFile(String filePath) throws IOException {
    String content = Files.readString(Path.of(filePath));
    String format = getFormat(filePath);

    return Parser.parse(content, format);
  }

  private static String getFormat(String filePath) {
    String extension = filePath.substring(filePath.lastIndexOf('.') + 1).toLowerCase();

    if (extension.equals("yml")) {
      return "yaml";
    }

    return extension;
  }
}

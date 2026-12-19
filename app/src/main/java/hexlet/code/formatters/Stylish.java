package hexlet.code.formatters;

import java.util.List;
import java.util.Map;

public class Stylish {

  public static String format(List<Map<String, Object>> diff) {
    StringBuilder result = new StringBuilder("{\n");

    for (Map<String, Object> node : diff) {
      String key = (String) node.get("key");
      String status = (String) node.get("status");

      switch (status) {
        case "unchanged":
          result.append("    ").append(key).append(": ").append(node.get("value")).append("\n");
          break;
        case "added":
          appendLine(result, "+", key, node.get("value"));
          break;
        case "removed":
          appendLine(result, "-", key, node.get("value"));
          break;
        case "changed":
          appendLine(result, "-", key, node.get("oldValue"));
          appendLine(result, "+", key, node.get("newValue"));
          break;
        default:
          throw new IllegalArgumentException("Unknown status: " + status);
      }
    }

    return result.append("}").toString();
  }

  private static void appendLine(StringBuilder result, String sign, String key, Object value) {
    result
        .append("  ")
        .append(sign)
        .append(" ")
        .append(key)
        .append(": ")
        .append(value)
        .append("\n");
  }
}

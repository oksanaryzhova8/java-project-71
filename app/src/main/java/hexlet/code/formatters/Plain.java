package hexlet.code.formatters;

import java.util.List;
import java.util.Map;

public class Plain {

  public static String format(List<Map<String, Object>> diff) {
    StringBuilder result = new StringBuilder();

    for (Map<String, Object> node : diff) {
      String key = (String) node.get("key");
      String status = (String) node.get("status");

      switch (status) {
        case "unchanged":
          break;
        case "added":
          result
              .append("Property '")
              .append(key)
              .append("' was added with value: ")
              .append(stringify(node.get("value")))
              .append("\n");
          break;
        case "removed":
          result.append("Property '").append(key).append("' was removed\n");
          break;
        case "changed":
          result
              .append("Property '")
              .append(key)
              .append("' was updated. From ")
              .append(stringify(node.get("oldValue")))
              .append(" to ")
              .append(stringify(node.get("newValue")))
              .append("\n");
          break;
        default:
          throw new IllegalArgumentException("Unknown status: " + status);
      }
    }

    return result.toString().stripTrailing();
  }

  private static String stringify(Object value) {
    if (value == null) {
      return "null";
    }

    if (value instanceof String) {
      return "'" + value + "'";
    }

    if (value instanceof Map || value instanceof List) {
      return "[complex value]";
    }

    return value.toString();
  }
}

package hexlet.code;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class DiffBuilder {

  public static List<Map<String, Object>> build(
      Map<String, Object> data1, Map<String, Object> data2) {

    Set<String> keys = new TreeSet<>();
    keys.addAll(data1.keySet());
    keys.addAll(data2.keySet());

    List<Map<String, Object>> diff = new ArrayList<>();

    for (String key : keys) {
      Map<String, Object> node = new LinkedHashMap<>();
      node.put("key", key);

      if (!data1.containsKey(key)) {
        node.put("status", "added");
        node.put("value", data2.get(key));
      } else if (!data2.containsKey(key)) {
        node.put("status", "removed");
        node.put("value", data1.get(key));
      } else if (Objects.equals(data1.get(key), data2.get(key))) {
        node.put("status", "unchanged");
        node.put("value", data1.get(key));
      } else {
        node.put("status", "changed");
        node.put("oldValue", data1.get(key));
        node.put("newValue", data2.get(key));
      }

      diff.add(node);
    }

    return diff;
  }
}

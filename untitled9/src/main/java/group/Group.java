package group;

import java.util.List;
import java.util.Map;

public class Group {
    private final Map<String, List<String>> data;

    public Group(Map<String, List<String>> data) {
        this.data = data;
    }

    public List<String> members(String id) {
        return data.getOrDefault(id, List.of());
    }
}
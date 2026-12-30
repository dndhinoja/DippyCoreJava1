package dippy.com.dp.corejava;

import java.util.HashMap;
import java.util.Map;

public final class ImmutableClass {
    private final int regNo;
    private final String name;
    private final Map<String, String> metaData;

    public ImmutableClass(int regNo, String name, Map<String, String> metaData) {
        this.regNo = regNo;
        this.name = name;

        Map<String, String> tempMap = new HashMap<>();
        for(Map.Entry<String, String> entry: metaData.entrySet()){
            tempMap.put(entry.getKey(), entry.getValue());
        }

        this.metaData = tempMap;
    }

    public int getRegNo() {
        return regNo;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getMetaData() {
        Map<String, String> tempMap = new HashMap<>();
        for(Map.Entry<String, String> entry: metaData.entrySet()){
            tempMap.put(entry.getKey(), entry.getValue());
        }
        return tempMap;
    }
}

class ImmutableClassDisplay{
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("1","first");
        map.put("2", "Second");

        ImmutableClass immutableClass = new ImmutableClass(1, "ABC", map);

        System.out.println(map.put("3", "Third"));
        System.out.println(map.entrySet());
        System.out.println(immutableClass.getMetaData().entrySet());
        System.out.println(immutableClass.getMetaData().put("4", "Fourth"));
        System.out.println(immutableClass.getMetaData().entrySet());
        System.out.println(map.entrySet());
    }
}

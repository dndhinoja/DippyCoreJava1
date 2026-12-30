package dippy.com.dp.corejava;

import java.util.HashMap;
import java.util.Map;

public final class ImmutableClass1 {
    private final int regNo;
    private final String name;
    private final Map<String, String> metaData;

    private ImmutableClass1(int regNo, String name, Map<String, String> metaData) {
        this.regNo = regNo;
        this.name = name;
        Map<String, String> tempMap = new HashMap<>();
        for(Map.Entry<String,String> entry: metaData.entrySet()){
            tempMap.put(entry.getKey(),entry.getValue());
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

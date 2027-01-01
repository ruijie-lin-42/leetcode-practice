import java.util.*;

public class TimeBasedKeyValueStore {

    // 实现一个数据结构，类似map，但是需要能够set的时候附带一个时间戳，value可以有多个值，每次get返回小于但是最接近给定时间戳的value，没有就返回空字符串
    // 其实思路很简单，因为保证时间戳是按照升序插入的，所以直接get的时候二分查找就行了，或者使用java的TreeMap
    static void main() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);
        System.out.println("expected \"bar\", actual \"" + timeMap.get("foo", 1) + "\"");
        System.out.println("expected \"bar\", actual \"" + timeMap.get("foo", 3) + "\"");
        timeMap.set("foo", "bar2", 4);
        System.out.println("expected \"bar2\", actual \"" + timeMap.get("foo", 4) + "\"");
        System.out.println("expected \"bar2\", actual \"" + timeMap.get("foo", 5) + "\"");
        System.out.println("==========================================================================");
        timeMap = new TimeMap();
        timeMap.set("love", "high", 10);
        timeMap.set("love", "low", 20);
        System.out.println("expected \"\", actual \"" + timeMap.get("love", 5) + "\"");
        System.out.println("expected \"high\", actual \"" + timeMap.get("love", 10) + "\"");
        System.out.println("expected \"high\", actual \"" + timeMap.get("love", 15) + "\"");
        System.out.println("expected \"low\", actual \"" + timeMap.get("love", 20) + "\"");
        System.out.println("expected \"low\", actual \"" + timeMap.get("love", 25) + "\"");
    }

}

// 简单一点的TreeMap实现
// 153ms beats 28.81% 108.94mb beats 7.64%
class TimeMap {

    private final Map<String, TreeMap<Integer, String>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, (_) -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> values = map.get(key);
        if(values == null) return "";
        Map.Entry<Integer, String> value = values.floorEntry(timestamp);
        return value == null ? "" : value.getValue();
    }
}

// 自己手写二分查找
// 164ms beats 13。56% 109.12mb beats 5.60%
//class TimeMap {
//
//    private final Map<String, List<Object[]>> map;
//
//    public TimeMap() {
//        map = new HashMap<>();
//    }
//
//    public void set(String key, String value, int timestamp) {
//        map.computeIfAbsent(key, (_) -> new ArrayList<>()).add(new Object[]{timestamp, value});
//    }
//
//    public String get(String key, int timestamp) {
//        List<Object[]> values = map.getOrDefault(key, List.of());
//        if (values.isEmpty()) return "";
//        int left = 0, right = values.size() - 1, mid;
//        while (left <= right) {
//            mid = left + (right - left) / 2;
//            if ((int) values.get(mid)[0] <= timestamp) left = mid + 1;
//            else right = mid - 1;
//        }
//        return right >= 0 ? (String) values.get(right)[1] : "";
//    }
//}
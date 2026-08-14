public class Tests {
    static void main() {
        VersionedMap<String,Integer> map = new VersionedMap();
        map.put("alice",20);
        map.transform("alice",val->val*2);
        System.out.println(map.get("alice"));
    }
}

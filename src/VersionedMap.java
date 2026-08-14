import java.util.HashMap;

public class VersionedMap<K,V> {

    final private HashMap<K,V> internalMap;

    public VersionedMap() {
        this.internalMap = new HashMap<>();
    }

    public V get(K key){
        if (!internalMap.containsKey(key)){
            throw new MissingKeyException("cannot get value since key is not in map");
        }
        return internalMap.get(key);
    }
    public boolean containsKey(K key){
        return internalMap.containsKey(key);
    }
    public int size(){
        return internalMap.size();
    }
    public Change<K, V> execute(
            MapCommand<K, V> command
    ){
        return command.execute(internalMap);
    }

}

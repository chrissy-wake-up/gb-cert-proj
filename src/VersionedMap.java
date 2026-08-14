import java.util.HashMap;
import java.util.function.UnaryOperator;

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

    public Change<K,V> put(K key, V value){
        return execute(new PutCommand<>(key,value));
    }

    public Change<K,V> remove(K key){
        return execute(new RemoveCommand<>(key));
    }

    public Change<K,V> transform(K key, UnaryOperator<V> transformation){
        return execute(new TransformCommand<>(key, transformation));
    }

}

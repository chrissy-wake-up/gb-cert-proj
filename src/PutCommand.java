import java.util.Map;

public class PutCommand<K,V> extends MapCommand<K,V> {
    private V value;
    protected PutCommand(K key, V value) {
        super(key);
        this.value = value;
    }

    @Override
    public Change<K, V> execute(Map<K, V> currentValues) {
        EntryState<V> before = new EntryState<>(currentValues.getOrDefault(getKey(),null));
        EntryState<V> after = new EntryState<>(value);
        currentValues.put(getKey(),value);
        return new Change<>(getKey(),before,after,Operation.PUT);
    }
}

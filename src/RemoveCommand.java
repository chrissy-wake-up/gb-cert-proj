import java.util.Map;

public class RemoveCommand<K,V> extends MapCommand<K,V> {
    protected RemoveCommand(K key) {
        super(key);
    }

    @Override
    public Change<K, V> execute(Map<K, V> currentValues) {
        if (!currentValues.containsKey(getKey())){
            throw new MissingKeyException("no key to remove");
        }
        currentValues.remove(getKey());
        EntryState<V> before = new EntryState<>(currentValues.get(getKey()));
        EntryState<V> after = new EntryState<>();
        return new Change<>(getKey(),before,after,Operation.REMOVE);
    }
}

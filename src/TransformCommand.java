import java.util.Map;
import java.util.function.UnaryOperator;

public class TransformCommand<K,V> extends MapCommand<K,V> {
    private UnaryOperator<V> transformation;
    protected TransformCommand(K key, UnaryOperator<V> transformation) {
        this.transformation = transformation;
        super(key);
    }

    @Override
    public Change<K, V> execute(Map<K, V> currentValues) {
        if (!currentValues.containsKey(getKey())){
            throw new MissingKeyException("no key to remove");
        }
        EntryState<V> before = new EntryState<V>(currentValues.get(getKey()));
        V value = transformation.apply(currentValues.get(getKey()));
        if (value == null){
            throw new InvalidValueException("transformation resulted in null");
        }
        EntryState<V> after = new EntryState<>(value);
        currentValues.put(getKey(),value);
        return new Change<>(getKey(),before,after,Operation.TRANSFORM);
    }
}

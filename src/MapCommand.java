public abstract class MapCommand<K, V> {

    private final K key;

    protected MapCommand(K key) {
        // ...
    }

    public final K getKey() {
        // ...
    }

    public abstract Change<K, V> execute(
            VersionedMap<K, V> currentValues
    );
}

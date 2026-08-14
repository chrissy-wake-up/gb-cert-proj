public record Change<K, V>(
        K key,
        EntryState<V> before,
        EntryState<V> after,
        Operation operationType
) {
}

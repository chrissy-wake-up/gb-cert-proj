import java.util.Collection;
import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

public class VersionedMap<K,V> {

    final private HashMap<K,V> internalMap;

    ChangeNode<K,V> lastChange = new ChangeNode<>(null,null);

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
        Change<K, V> ret = command.execute(internalMap);
        lastChange = new ChangeNode<K,V>(ret,lastChange);
        return ret;
    }

    private Change<K, V> executeNoLastChange(
            MapCommand<K, V> command
    ){
        Change<K, V> ret = command.execute(internalMap);
        return ret;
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

    public void undo(){
        if (lastChange.change==null){
            throw new NothingToUndoException("no command left to undo");
        }
        MapCommand<K,V> undoCommand = lastChange.reverse();
        executeNoLastChange(undoCommand);
        lastChange=lastChange.pre;
    }

    public void redo(){
        if (lastChange.getNext()==null){
            throw new NothingToRedoException("no command left to redo");
        }
        MapCommand<K,V> redoCommand = lastChange.getNext().recreate();
        executeNoLastChange(redoCommand);
        lastChange=lastChange.getNext();
    }

    public void executeAll(
            Collection<? extends MapCommand<K, V>> commands,
            Consumer<? super Change<K, V>> successHandler,
            Consumer<? super MapException> errorHandler
    ){
        for (MapCommand<K,V> command:commands){
            try {
                Change<K, V> change = execute(command);
                successHandler.accept(change);
            } catch (MapException e) {
                errorHandler.accept(e);
            }
        }
    }


    //for testing purposes (does not include the command history)
    public String toString(){
        return internalMap.toString();
    }
}

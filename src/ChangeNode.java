public class ChangeNode<K,V> {
    public final Change<K,V> change;
    public final ChangeNode<K,V> pre;
    private ChangeNode<K,V> next;
    public ChangeNode(Change<K,V> change,ChangeNode<K,V> pre){
        this.pre = pre;
        this.change = change;
        if (pre!=null) {
            pre.next = this;
        }
    }
    public ChangeNode<K,V> getNext(){
        return this.next;
    }
    public MapCommand<K,V> reverse(){
        if (change.before().exists()){
            return new PutCommand<>(change.key(),change.before().value());
        } else {
            return new RemoveCommand<>(change.key());
        }
    }
    public MapCommand<K,V> recreate(){
        if (change.after().exists()){
            return new PutCommand<>(change.key(),change.after().value());
        } else {
            return new RemoveCommand<>(change.key());
        }
    }
}
//linked-list node to keep track of undo/redos
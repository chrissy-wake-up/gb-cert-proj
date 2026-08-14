public record EntryState<V>(
        boolean exists,
        V value
) {
    public EntryState(boolean exists, V value) {
        if (!exists){
            this.value=null;
            this.exists=false;
        } else if (value==null){
            this.exists=false;
            this.value=null;
        } else {
            this.exists=true;
            this.value=value;
        }
    }
    public EntryState(V value) {
        this(true, value);
    }
    public EntryState(){
        this(false,null);
    }
}

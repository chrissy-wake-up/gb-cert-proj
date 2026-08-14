public enum Operation {
    PUT(false),
    REMOVE(true),
    TRANSFORM(true);
    public final boolean requiresExistingKey;
    private Operation(boolean requiresExistingKey){
        this.requiresExistingKey=requiresExistingKey;
    }
}

import java.util.function.Function;

public record Test<M>(String name,Object expectedValue, M input, Function<M,Object> test) {
    public boolean runTest(){
        if (expectedValue instanceof Exception){
            Object value;
            try{
                test.apply(input);
                value = null;
            } catch(Exception e){
                value = e;
            }
            if (expectedValue == value) {
                System.out.println("\033[0;32m" + name + " passed\033[0m");
                return true;
            } else {
                System.out.println("\033[0;31m" + name + " failed, expected exception: " + expectedValue.getClass().getSimpleName() + ", instead got:" + (value==null?"no exception":value.getClass().getSimpleName()) + "\033[0m");
                return false;
            }
        }
        else{
            Object value = test.apply(input);
            if (expectedValue == value) {
                System.out.println("\033[0;32m" + name + " passed\033[0m");
                return true;
            } else {
                System.out.println("\033[0;31m" + name + " failed, expected: " + expectedValue + ", instead got:" + value + "\033[0m");
                return false;
            }
        }
    }
}
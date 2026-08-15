import java.util.function.Function;
import java.util.function.Supplier;

public record Test(String name,Object expectedValue, Supplier<Object> test) {
    public boolean runTest(){
        if (expectedValue instanceof Exception){
            Object value;
            try{
                test.get();
                value = null;
            } catch(Exception e){
                value = e;
            }
            if (value==null?false:expectedValue.getClass().isAssignableFrom(value.getClass()) ) {
                System.out.println("\033[0;32m" + name + " passed\033[0m");
                return true;
            } else {
                System.out.println("\033[0;31m" + name + " failed, expected exception: " + expectedValue.getClass().getSimpleName() + ", instead got:" + (value==null?"no exception":value.getClass().getSimpleName()) + "\033[0m");
                return false;
            }
        }
        else{
            Object value;
            try {
                value = test.get();
            } catch (Exception e) {
                System.out.println("\033[0;31m" + name + " failed, got unexpected exception\033[0m");
                return false;
            }
            if (value==null?expectedValue==null:expectedValue.equals(value)) {
                System.out.println("\033[0;32m" + name + " passed\033[0m");
                return true;
            } else {
                System.out.println("\033[0;31m" + name + " failed, expected: " + expectedValue + ", instead got:" + value + "\033[0m");
                return false;
            }
        }
    }
}
import java.util.ArrayList;
import java.util.List;

public class Tester {
    static void main() {
        VersionedMap<String,Integer> map = new VersionedMap<>();
        map.put("herro",1869);
        map.put("skin",4);
        map.put("flower pot",14);
        map.put("blush",23);
        map.put("blus",47);
        map.put("flower",89);
        map.put("calculator",50);
        map.put("cacl",35);
        map.put("clock",64);
        List<MapCommand<String,Integer>> commands = List.of(
                new RemoveCommand<>("fah"),
                new PutCommand<>("brainrot",67),
                new TransformCommand<String,Integer>("skin",v->v*60)
        );
        Test[] tests = new Test[]{
                new Test("addKey",1967, ()->{map.put("hehe",1967);return map.get("hehe");}),
                new Test("switchValue",2, ()->{map.put("herro",2);return map.get("herro");}),
                new Test("removeKey",new MissingKeyException(""),()->{map.remove("blush");return map.get("blush");}),
                new Test("switchValueWithLambda",8, ()->{map.transform("skin",v->v*2);return map.get("skin");}),
                new Test("undoAfterPut",new MissingKeyException(""),()->{map.put("aaa",67);map.undo();return map.get("aaa");}),
                new Test("undoAfterChangeValue",14,()->{map.put("flower pot",76);map.undo();return map.get("flower pot");}),
                new Test("undoAfterRemove",14,()->{map.remove("flower pot");map.undo();return map.get("flower pot");}),
                new Test("undoAfterTransform",8, ()->{map.transform("skin",v->v*2);map.undo();return map.get("skin");}),
                new Test("multipleConsecutiveUndos", List.of(50,35,64),()->{map.put("calculator",87654);map.remove("cacl");map.transform("clock",v->v%5+10);map.undo();map.undo();map.undo();
                int a=map.get("calculator"),b= map.get("cacl"),c=map.get("clock");return List.of(a,b,c);}),
                new Test("multipleConsecutiveRedos", List.of(87654,64%5+10),()->{map.redo();map.redo();map.redo();int a=map.get("calculator"),c=map.get("clock");return List.of(a,c);}),
                new Test("actionAfterUndoClearsTheRedoStack", new NothingToRedoException(""), ()->{map.undo();map.put("n",1994);map.redo();return null;}),
                new Test("undoNothingToCancel", new NothingToUndoException(""), ()->{VersionedMap<Integer,Integer> map1=new VersionedMap<>(); map1.undo(); return null;}),
                new Test("redoNothingToRedo", new NothingToRedoException(""), ()->{map.put("ah",0);map.redo();return null;}),
                new Test("removingWithNoKey", new MissingKeyException(""), ()->{map.remove("nonexistent-key");return null;}),
                new Test("changingWithNoKey", new MissingKeyException(""),()->{map.transform("nonexistent-key",v->v^789);return null;}),
                new Test("lambdaReturningNull", new InvalidValueException(""), ()->{map.transform("blus",v->null);return null;}),
                new Test("undeterministicLambda", num, ()->{map.put("herro",generateNumber());map.undo();map.redo();return map.get("herro");}),
                new Test("executeAllWhenSomeFail",null,()->{
                    map.executeAll(commands,(c)->{System.out.print("change: "+c.key()+" ");},(e)->{System.out.print("error: "+e.getMessage().split("\n")[0]+" ");});
                    return null;})
        };
        for (int i=0; i<tests.length; i++){
            Test test = tests[i];
            System.out.print(i+1+" ");
            test.runTest();
        }
    }
    private static int num=(int)(Math.random()*10);
    public static int generateNumber(){
        int ret = num;
        num = (int)(Math.random()*10);
        return ret;
    }
}
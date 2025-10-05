package andimarek;

import org.openjdk.jcstress.annotations.Actor;
import org.openjdk.jcstress.annotations.Expect;
import org.openjdk.jcstress.annotations.JCStressTest;
import org.openjdk.jcstress.annotations.Outcome;
import org.openjdk.jcstress.annotations.State;
import org.openjdk.jcstress.infra.results.ZZZ_Result;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;


@JCStressTest
@Outcome(id = ".*", expect = Expect.ACCEPTABLE_INTERESTING, desc = "Interesting")
@State
public class CasConcurrencyTest {


    int value;
    static final VarHandle VALUE;


    static {
        try {
            VALUE = MethodHandles.lookup().findVarHandle(CasConcurrencyTest.class, "value", int.class);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Actor
    public void a1(ZZZ_Result r) {
        r.r1 = VALUE.weakCompareAndSetPlain(this, 0, 1);
    }

    @Actor
    public void a2(ZZZ_Result r) {
        r.r2 = VALUE.weakCompareAndSetPlain(this, 0, 1);
    }

    @Actor
    public void a3(ZZZ_Result r) {
        r.r3 = VALUE.weakCompareAndSetPlain(this, 0, 1);
    }


}

package andimarek;

import org.openjdk.jcstress.annotations.Actor;
import org.openjdk.jcstress.annotations.Arbiter;
import org.openjdk.jcstress.annotations.Expect;
import org.openjdk.jcstress.annotations.JCStressTest;
import org.openjdk.jcstress.annotations.Outcome;
import org.openjdk.jcstress.annotations.State;
import org.openjdk.jcstress.infra.results.I_Result;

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
    public void a1() {
        for (int i = 0; i < 10; i++) {
            while (true) {
                int v = (int) VALUE.get(this);
                if (VALUE.weakCompareAndSetPlain(this, v, v + 1)) {
                    break;
                }
            }
        }
    }

    @Actor
    public void a2() {
        for (int i = 0; i < 10; i++) {
            while (true) {
                int v = (int) VALUE.get(this);
                if (VALUE.weakCompareAndSetPlain(this, v, v + 1)) {
                    break;
                }
            }
        }
    }

    @Actor
    public void a3() {
        for (int i = 0; i < 10; i++) {
            while (true) {
                int v = (int) VALUE.get(this);
                if (VALUE.weakCompareAndSetPlain(this, v, v + 1)) {
                    break;
                }
            }
        }
    }

    @Arbiter
    public void arbiter(I_Result r) {
        r.r1 = value;
    }


}

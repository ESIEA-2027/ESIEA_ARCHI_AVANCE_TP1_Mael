package step1;

public class Baz extends Foo {
    public Baz() {
        super("step1.Baz");
    }

    @Override
    protected void doSomethingExtended() {
        System.out.println("Extended by step1.Baz !");
    }
}

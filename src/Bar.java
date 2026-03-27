public class Bar extends Foo {
    protected String anotherThing;

    public Bar(String aThing, String anotherThing) {
        super(aThing);
        this.anotherThing = anotherThing;
    }

    @Override
    protected void doSomethingExtended() {
        System.out.println("Extended by Bar !");
    }
}

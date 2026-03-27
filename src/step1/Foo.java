package step1;

public abstract class Foo {
    public static String madeBy = "Maël";
    private String aThing;
    private String anotherThing;

    public Foo(String aThing) {
        this.aThing = aThing;
        this.anotherThing = "";
    }

    public static int doStaticSomething(int i) {
        return i + 1;
    }

    public String getaThing() {
        return aThing;
    }

    public void setaThing(String aThing) {
        this.aThing = aThing;
    }

    public void doSomething() {
        System.out.println("foo !");
        this.doSomethingExtended();
    }

    protected abstract void doSomethingExtended();

    private String doSomethingInternally() {
        return "Ce que tu veux !" + this.aThing;
    }

}

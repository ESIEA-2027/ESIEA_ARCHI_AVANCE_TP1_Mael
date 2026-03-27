package step2.common;

public class Named {
    protected final String name;

    public Named(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Named{" +
            "name='" + this.name + '\'' +
            '}';
    }

    public boolean is(String name) {
        return this.name.equals(name);
    }
}

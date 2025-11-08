package m9.hm.Composite;


public abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract long getSize();

    public void display() {
        display("");
    }

    protected abstract void display(String indent);
}
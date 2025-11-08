package m9.hm.Composite;


public class File extends FileSystemComponent {
    private final long size;

    public File(String name, long size) {
        super(name);
        if (size < 0) throw new IllegalArgumentException("Размер не может быть отрицательным");
        this.size = size;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    protected void display(String indent) {
        System.out.println(indent + "- " + name + " (file, " + size + " bytes)");
    }
}
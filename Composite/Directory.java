package m9.hm.Composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Directory extends FileSystemComponent {
    private final List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemComponent c : children) {
            total += c.getSize();
        }
        return total;
    }

    @Override
    protected void display(String indent) {
        System.out.println(indent + "+ " + name + " (dir, " + getSize() + " bytes)");
        String childIndent = indent + "    ";
        for (FileSystemComponent c : children) {
            c.display(childIndent);
        }
    }

    public List<FileSystemComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public boolean contains(FileSystemComponent component) {
        for (FileSystemComponent c : children) {
            if (c == component) return true;
            if (c instanceof Directory) {
                if (((Directory) c).contains(component)) return true;
            }
        }
        return false;
    }

    public boolean addComponent(FileSystemComponent component) {
        if (component == null) {
            System.out.println("Нельзя добавить null компонент.");
            return false;
        }
        if (component == this) {
            System.out.println("Нельзя добавить директорию в саму себя: " + name);
            return false;
        }
        for (FileSystemComponent c : children) {
            if (c.getName().equals(component.getName())) {
                System.out.println("Компонент с именем '" + component.getName() + "' уже существует в директории '" + name + "'.");
                return false;
            }
        }
        if (component instanceof Directory) {
            Directory toAdd = (Directory) component;
            if (toAdd.contains(this)) {
                System.out.println("Нельзя добавить: это создаст циклическую ссылку (директория '" + component.getName() + "' уже содержит '" + name + "').");
                return false;
            }
        }
        children.add(component);
        System.out.println("Добавлен компонент '" + component.getName() + "' в директорию '" + name + "'.");
        return true;
    }

    public boolean removeComponent(FileSystemComponent component) {
        if (component == null) {
            System.out.println("Нельзя удалить null компонент.");
            return false;
        }
        boolean removed = children.remove(component);
        if (removed) {
            System.out.println("Удалён компонент '" + component.getName() + "' из директории '" + name + "'.");
            return true;
        } else {
            System.out.println("Компонент '" + component.getName() + "' не найден в директории '" + name + "'.");
            return false;
        }
    }

    public boolean removeComponentByName(String componentName) {
        for (FileSystemComponent c : new ArrayList<>(children)) {
            if (c.getName().equals(componentName)) {
                children.remove(c);
                System.out.println("Удалён компонент '" + componentName + "' из директории '" + name + "'.");
                return true;
            }
        }
        System.out.println("Компонент с именем '" + componentName + "' не найден в директории '" + name + "'.");
        return false;
    }
}
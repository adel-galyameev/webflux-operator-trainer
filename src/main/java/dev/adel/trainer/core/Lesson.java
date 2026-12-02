package dev.adel.trainer.core;
import java.util.List;

public record Lesson(String type, String name, String task, String id, String className,
                     List<Example> examples, String javadoc) {
    public record Example(int scenario, String title, List<String> values, String error, boolean cancel) {}
    public Exercise instantiate(boolean solution) {
        String name = "dev.adel.trainer." + (solution ? "solutions" : "exercises") + "." + type.toLowerCase() + "." + className;
        try { return (Exercise) Class.forName(name).getDeclaredConstructor().newInstance(); }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Cannot create " + name, e); }
    }
}

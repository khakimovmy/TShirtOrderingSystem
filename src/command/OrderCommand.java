package command;

public interface OrderCommand {
    boolean execute();

    void undo();

    String getDescription();
}

package command;

public interface OrderCommand {
    void execute();

    void undo();

    void getDescription();
}

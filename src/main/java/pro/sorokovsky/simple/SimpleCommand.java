package pro.sorokovsky.simple;

import pro.sorokovsky.console.commands.Command;
import pro.sorokovsky.console.commands.Context;

public class SimpleCommand extends Command {
    @Override
    protected String getName() {
        return "Простий рівень";
    }

    @Override
    public void execute(Context context) {
        for (int i = 0; i < 10; i++) {
            final var thread = new ChildThread();
            thread.start();
        }
    }
}

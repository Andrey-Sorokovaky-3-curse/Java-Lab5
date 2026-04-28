package pro.sorokovsky.normal;

import pro.sorokovsky.console.commands.Command;
import pro.sorokovsky.console.commands.Context;

public class NormalCommand extends Command {
    @Override
    protected String getName() {
        return "Середній рівень";
    }

    @Override
    public void execute(Context context) {
        final var threads = new ChildThreadGroup[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new ChildThreadGroup();
            threads[i].start();
        }
        for (var thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

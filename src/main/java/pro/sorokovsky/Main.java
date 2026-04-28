package pro.sorokovsky;

import pro.sorokovsky.console.commands.Context;
import pro.sorokovsky.console.commands.ExitCommand;
import pro.sorokovsky.hard.FirstHardCommand;
import pro.sorokovsky.hard.SecondHardTask;
import pro.sorokovsky.normal.NormalCommand;
import pro.sorokovsky.simple.SimpleCommand;

public class Main {
    public static void main(String[] args) {
        final var context = new Context("Головне меню");
        final var hardContext = new Context("Складний рівень");
        hardContext.addCommand(new ExitCommand());
        hardContext.addCommand(new FirstHardCommand());
        hardContext.addCommand(new SecondHardTask());
        context.addCommand(new ExitCommand());
        context.addCommand(new SimpleCommand());
        context.addCommand(new NormalCommand());
        context.addCommand(hardContext);
        context.start();
    }
}

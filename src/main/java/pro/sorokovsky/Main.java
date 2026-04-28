package pro.sorokovsky;

import pro.sorokovsky.console.commands.Context;
import pro.sorokovsky.console.commands.ExitCommand;
import pro.sorokovsky.normal.NormalCommand;
import pro.sorokovsky.simple.SimpleCommand;

public class Main {
    public static void main(String[] args) {
        final var context = new Context("Головне меню");
        context.addCommand(new ExitCommand());
        context.addCommand(new SimpleCommand());
        context.addCommand(new NormalCommand());
        context.start();
    }
}

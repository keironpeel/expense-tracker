package commands;

import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
    name = "expense-tracker",
    subcommands = {
            AddExpenseCommand.class,
            ListExpensesCommand.class,
            DeleteExpenseCommand.class,
            ExpensesSummaryCommand.class
    }
)
class ExpenseTrackerCommand implements Callable<Integer> {
    public static void main(String... args) {
        int exitCode = new CommandLine(new ExpenseTrackerCommand(), new DependencyInjectionFactory()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("Hello world!");
        return 0;
    }
}

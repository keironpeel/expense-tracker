package commands;

import core.ExpenseService;
import picocli.CommandLine;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.concurrent.Callable;

@CommandLine.Command(name = "summary")
class ExpensesSummaryCommand implements Callable<Integer> {
    @CommandLine.Option(names = {"-m", "--month"})
    int month = 0;

    private final ExpenseService expenseService;

    public ExpensesSummaryCommand(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    public static void main(String... args) {
        int exitCode = new CommandLine(ExpensesSummaryCommand.class, new DependencyInjectionFactory()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        String total = expenseService.summarise(month);

        if (month == 0) {
            System.out.format("Total expenses: $%s", total);
        } else {
            Month monthEnum = Month.of(month);
            String monthName = monthEnum.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            System.out.format("Total expenses for %s: $%s", monthName, total);
        }
        return 0;
    }
}

package commands;

import core.ExpenseService;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "add")
class AddExpenseCommand implements Callable<Integer> {
    @CommandLine.Option(names = {"-d", "--description"}, required = true)
    String desc;

    @CommandLine.Option(names = {"-a", "--amount"}, required = true)
    double amount;

    private final ExpenseService expenseService;

    public AddExpenseCommand(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    public static void main(String... args) {
        int exitCode = new CommandLine(AddExpenseCommand.class, new DependencyInjectionFactory()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        int id = expenseService.addExpense(desc, amount);
        System.out.format("Expense added successfully (ID: %s)\n", id);
        return 0;
    }
}

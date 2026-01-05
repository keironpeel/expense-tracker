package commands;

import core.ExpenseService;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "delete")
class DeleteExpenseCommand implements Callable<Integer> {
    @CommandLine.Option(names = "--id", required = true)
    int id;

    private final ExpenseService expenseService;

    public DeleteExpenseCommand(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    public static void main(String... args) {
        int exitCode = new CommandLine(DeleteExpenseCommand.class, new DependencyInjectionFactory()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        boolean deleted = expenseService.deleteExpense(id);

        if (deleted) {
            System.out.format("Expense (ID: %s) deleted successfully", id);
        } else {
            System.out.format("No expense with (ID: %s) found", id);
        }
        return 0;
    }
}

package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.ExpenseRepository;
import core.ExpenseService;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "list")
class ListExpensesCommand implements Callable<Integer> {

    private final ExpenseService expenseService;

    public ListExpensesCommand(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    public static void main(String... args) {
        int exitCode = new CommandLine(new ListExpensesCommand(new ExpenseService(new ExpenseRepository(new ObjectMapper())))).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        StringBuilder output = expenseService.listExpenses();
        System.out.println(output);
        return 0;
    }
}

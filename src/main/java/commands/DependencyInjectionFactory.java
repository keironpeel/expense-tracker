package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.ExpenseRepository;
import core.ExpenseService;
import picocli.CommandLine;

public class DependencyInjectionFactory implements CommandLine.IFactory {
    private final ExpenseService expenseService;

    public DependencyInjectionFactory() {
        this.expenseService = new ExpenseService(new ExpenseRepository(new ObjectMapper()));
    }

    @Override
    public <K> K create(Class<K> cls) throws Exception {
        if (cls == AddExpenseCommand.class) {
            return (K) new AddExpenseCommand(expenseService);
        }
        if (cls == ListExpensesCommand.class) {
            return (K) new ListExpensesCommand(expenseService);
        }
        if (cls == DeleteExpenseCommand.class) {
            return (K) new DeleteExpenseCommand(expenseService);
        }
        if (cls == ExpensesSummaryCommand.class) {
            return (K) new ExpensesSummaryCommand(expenseService);
        }
        // Fallback to default factory for other classes
        return CommandLine.defaultFactory().create(cls);
    }

 }

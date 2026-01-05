package core;

import model.Expense;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    public ExpenseService(
            ExpenseRepository expenseRepository
    ) {
        this.expenseRepository = expenseRepository;
    }

    public StringBuilder listExpenses() {
        ArrayList<Expense> expenses = expenseRepository.getAll();

        if (expenses.isEmpty()) {
            return new StringBuilder("No expenses found.");
        }

        StringBuilder output = new StringBuilder(String.format("Id Date       Desc Amount%n"));

        for (Expense expense : expenses) {
            output.append(String.format(" %s %s %s $%s%n", expense.getId(), expense.getDate(), expense.getDesc(), String.format("%.2f", expense.getAmount())));
        }

        return output;
    }

    public int addExpense(String desc, double amount) {
        Expense expense = new Expense(this.generateNewExpenseId(), desc, amount);
        ArrayList<Expense> expensesArr = new ArrayList<>(List.of(expense));
        expenseRepository.save(expensesArr);
        return expense.getId();
    }

    public boolean deleteExpense(int id) {
        ArrayList<Expense> expenses = expenseRepository.getAll();
        boolean deleted = expenses.removeIf(expense -> expense.getId() == id);

        if (deleted) {
            expenseRepository.overwrite(expenses);
        }

        return deleted;
    }

    public String summarise(int month) {
        ArrayList<Expense> expenses = expenseRepository.getAll();
        double total = 0;

        for (Expense expense : expenses) {
            if (month == 0) {
                total = total + expense.getAmount();
                continue;
            }

            int expenseMonth = LocalDate.parse(expense.getDate()).getMonthValue();

            if (month == expenseMonth) {
                total = total + expense.getAmount();
            }
        }

        return String.format("%.2f", total);
    }

    private int generateNewExpenseId() {
        return expenseRepository.getAll().stream().mapToInt(Expense::getId).max().orElse(0) + 1;
    }
}

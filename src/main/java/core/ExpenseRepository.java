package core;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.Expense;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;

public class ExpenseRepository {
    private final String DATA_PATH = "data.json";
    private final ObjectMapper mapper;

    public ExpenseRepository(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public ArrayList<Expense> getAll() {
        boolean dataExists = Files.exists(Paths.get(DATA_PATH));
        File file = new File(DATA_PATH);

        if (dataExists) {
            try {
                Expense[] storedExpenses = mapper.readValue(file, Expense[].class);
                return new ArrayList<>(Arrays.asList(storedExpenses));
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        return new ArrayList<>();
    }

    public void save(ArrayList<Expense> expensesArr) {
        boolean dataExists = Files.exists(Paths.get(DATA_PATH));
        File file = new File(DATA_PATH);

        try {
            if (!dataExists) {
                mapper.writeValue(file, expensesArr);
            } else {
                Expense[] storedExpenses = mapper.readValue(file, Expense[].class);
                expensesArr.addAll(0, Arrays.asList(storedExpenses));
                mapper.writeValue(file, expensesArr);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public void overwrite(ArrayList<Expense> expensesArr) {
        File file = new File(DATA_PATH);

        try {
            mapper.writeValue(file, expensesArr);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}

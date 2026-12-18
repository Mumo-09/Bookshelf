
package com.example.bookshelf;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText edtTitle, edtAuthor, edtYear, edtSearch;
    private CheckBox checkAvailable;

    private Button btnAdd, btnUpdate, btnDelete, btnClear;

    private TextView txtCount;

    private LinearLayout bookListContainer;

    private DatabaseHelper databaseHelper;

    private int selectedBookId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);

        initializeViews();

        btnAdd.setOnClickListener(v -> addBook());

        btnUpdate.setOnClickListener(v -> updateBook());

        btnDelete.setOnClickListener(v -> confirmDelete());

        btnClear.setOnClickListener(v -> clearForm());

        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                refreshBooks(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        refreshBooks("");
    }

    private void initializeViews() {

        edtTitle = findViewById(R.id.edtTitle);
        edtAuthor = findViewById(R.id.edtAuthor);
        edtYear = findViewById(R.id.edtYear);
        edtSearch = findViewById(R.id.edtSearch);

        checkAvailable = findViewById(R.id.checkAvailable);

        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnClear = findViewById(R.id.btnClear);

        txtCount = findViewById(R.id.txtCount);

        bookListContainer =
                findViewById(R.id.bookListContainer);
    }

    // VALIDATE INPUT
    private boolean validateInput() {

        String title = edtTitle.getText().toString().trim();
        String author = edtAuthor.getText().toString().trim();
        String yearText = edtYear.getText().toString().trim();

        if (title.isEmpty()) {
            edtTitle.setError("Enter book title");
            edtTitle.requestFocus();
            return false;
        }

        if (author.isEmpty()) {
            edtAuthor.setError("Enter author");
            edtAuthor.requestFocus();
            return false;
        }

        if (yearText.isEmpty()) {
            edtYear.setError("Enter publication year");
            edtYear.requestFocus();
            return false;
        }

        int year;

        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException e) {
            edtYear.setError("Enter a valid year");
            edtYear.requestFocus();
            return false;
        }

        int currentYear =
                Calendar.getInstance().get(Calendar.YEAR);

        if (year < 1000 || year > currentYear) {
            edtYear.setError(
                    "Year must be between 1000 and " + currentYear);
            edtYear.requestFocus();
            return false;
        }

        return true;
    }

    // ADD BOOK
    private void addBook() {

        if (!validateInput()) {
            return;
        }

        String title = edtTitle.getText().toString().trim();
        String author = edtAuthor.getText().toString().trim();

        int year = Integer.parseInt(
                edtYear.getText().toString().trim());

        boolean available = checkAvailable.isChecked();

        long result = databaseHelper.addBook(
                title, author, year, available);

        if (result != -1) {

            Toast.makeText(this,
                    "Book added successfully",
                    Toast.LENGTH_SHORT).show();

            clearForm();
            refreshBooks(edtSearch.getText().toString());

        } else {

            Toast.makeText(this,
                    "Failed to add book",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // SELECT BOOK
    private void selectBook(DatabaseHelper.Book book) {

        selectedBookId = book.id;

        edtTitle.setText(book.title);
        edtAuthor.setText(book.author);
        edtYear.setText(String.valueOf(book.year));

        checkAvailable.setChecked(book.available);

        Toast.makeText(this,
                "Book selected",
                Toast.LENGTH_SHORT).show();
    }

    // UPDATE BOOK
    private void updateBook() {

        if (selectedBookId == -1) {
            Toast.makeText(this,
                    "Select a book first",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!validateInput()) {
            return;
        }

        String title = edtTitle.getText().toString().trim();
        String author = edtAuthor.getText().toString().trim();

        int year = Integer.parseInt(
                edtYear.getText().toString().trim());

        boolean available = checkAvailable.isChecked();

        int result = databaseHelper.updateBook(
                selectedBookId,
                title,
                author,
                year,
                available
        );

        if (result > 0) {

            Toast.makeText(this,
                    "Book updated successfully",
                    Toast.LENGTH_SHORT).show();

            clearForm();
            refreshBooks(edtSearch.getText().toString());

        } else {

            Toast.makeText(this,
                    "Book update failed",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // DELETE WITH CONFIRMATION
    private void confirmDelete() {

        if (selectedBookId == -1) {
            Toast.makeText(this,
                    "Select a book to delete",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Delete Book")
                .setMessage(
                        "Are you sure you want to delete this book?")
                .setPositiveButton("Yes", (dialog, which) -> {

                    int result =
                            databaseHelper.deleteBook(selectedBookId);

                    if (result > 0) {

                        Toast.makeText(this,
                                "Book deleted successfully",
                                Toast.LENGTH_SHORT).show();

                        clearForm();
                        refreshBooks(edtSearch.getText().toString());

                    } else {

                        Toast.makeText(this,
                                "Book deletion failed",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("No", (dialog, which) ->
                        dialog.dismiss())
                .show();
    }

    // CLEAR FORM
    private void clearForm() {

        selectedBookId = -1;

        edtTitle.setText("");
        edtAuthor.setText("");
        edtYear.setText("");

        checkAvailable.setChecked(true);

        edtTitle.setError(null);
        edtAuthor.setError(null);
        edtYear.setError(null);
    }

    // DISPLAY AND SEARCH BOOKS
    private void refreshBooks(String searchText) {

        bookListContainer.removeAllViews();

        ArrayList<DatabaseHelper.Book> books =
                databaseHelper.getBooks(searchText);

        for (DatabaseHelper.Book book : books) {

            TextView bookView = new TextView(this);

            String availability = book.available
                    ? "Available"
                    : "Not available";

            bookView.setText(
                    "ID: " + book.id +
                            "\nTitle: " + book.title +
                            "\nAuthor: " + book.author +
                            "\nYear: " + book.year +
                            "\nStatus: " + availability
            );

            // Make book details clearly visible.
            bookView.setTextColor(Color.parseColor("#172B4D"));

            bookView.setTextSize(16);

            bookView.setTypeface(null, Typeface.NORMAL);

            bookView.setBackgroundColor(Color.WHITE);

            bookView.setPadding(24, 24, 24, 24);

            bookView.setClickable(true);

            bookView.setFocusable(true);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 8, 0, 8);

            bookView.setLayoutParams(params);

            bookView.setOnClickListener(v -> selectBook(book));

            bookListContainer.addView(bookView);

            View divider = new View(this);

            LinearLayout.LayoutParams dividerParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            2
                    );

            divider.setLayoutParams(dividerParams);

            divider.setBackgroundColor(Color.LTGRAY);

            bookListContainer.addView(divider);
        }

        int total = databaseHelper.getBookCount();

        txtCount.setText("Total books: " + total);
        txtCount.setTextColor(Color.parseColor("#123B65"));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}

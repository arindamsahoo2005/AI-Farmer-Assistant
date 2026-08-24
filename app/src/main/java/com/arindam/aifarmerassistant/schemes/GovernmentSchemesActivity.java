package com.arindam.aifarmerassistant.schemes;

import android.os.Bundle;

import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.BaseActivity;

public class GovernmentSchemesActivity extends BaseActivity {

    private GovernmentSchemeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_government_schemes);

        RecyclerView recyclerView = findViewById(R.id.recyclerSchemes);
        SearchView searchView = findViewById(R.id.searchView);

        // Keep the search field compact, but make the magnifying-glass action
        // reliably expand/focus the query field on every Android theme.
        searchView.setIconifiedByDefault(true);
        searchView.setSubmitButtonEnabled(false);
        searchView.setOnSearchClickListener(v -> {
            searchView.requestFocus();
            android.view.inputmethod.InputMethodManager imm =
                    (android.view.inputmethod.InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(searchView.findViewById(androidx.appcompat.R.id.search_src_text),
                        android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        SchemeRepository repository = new SchemeRepository();

        adapter = new GovernmentSchemeAdapter(
                this,
                repository.getSchemes());

        recyclerView.setAdapter(adapter);

        // AppCompat SearchView inherits some platform colors that become
        // unreadable in dark mode. Force both hint and query text to the
        // app's Day/Night palette.
        int searchTextColor = getColor(R.color.app_text_primary);
        int searchHintColor = getColor(R.color.app_text_hint);
        int searchId = androidx.appcompat.R.id.search_src_text;
        android.widget.TextView searchText = searchView.findViewById(searchId);
        if (searchText != null) {
            searchText.setTextColor(searchTextColor);
            searchText.setHintTextColor(searchHintColor);
        }

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.getFilter().filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return false;
            }
        });

    }
}
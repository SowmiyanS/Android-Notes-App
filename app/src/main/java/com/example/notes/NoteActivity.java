package com.example.notes;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.Button;
import android.view.View;
import android.util.Log;
import android.content.Intent;
import android.content.Context;


public class NoteActivity extends AppCompatActivity {
    private EditText editText;
    private Button btn;
    private int id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note); // Make sure activity_note.xml exists
        
        editText = findViewById(R.id.note_edit_text_view);
        btn = findViewById(R.id.note_update_button);
        String contents = getIntent().getStringExtra("contents");
        int id = getIntent().getIntExtra("id", 0);
        editText.setText(contents);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.database.noteDao().save(editText.getText()+"", id);
            }
        });
    }

    @Override
    public void onPause() {
        super.onPause();
        MainActivity.database.noteDao().save(editText.getText()+"", id);
    }
}

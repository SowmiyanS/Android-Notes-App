package com.example.notes;

import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.util.Log;

import androidx.annotation.NonNull;
import android.content.Intent;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NotesViewHolder> {
    public static class NotesViewHolder extends RecyclerView.ViewHolder {
        LinearLayout containerView;
        TextView textView;

        NotesViewHolder(View view) {
            super(view);
            this.containerView = view.findViewById(R.id.note_row);
            this.textView = view.findViewById(R.id.note_row_text_view);

            containerView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Note current = (Note) containerView.getTag();
                    Intent intent = new Intent(view.getContext(), NoteActivity.class);
                    intent.putExtra("id", current.id);
                    intent.putExtra("contents", current.contents);
                    view.getContext().startActivity(intent);
                }
            });
        }
    }

    private List<Note> notes = new ArrayList<>();
    private NoteDatabase database;

    public void reload() {
        notes = MainActivity.database.noteDao().getAllNotes();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NotesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.note_row_layout, parent, false);
        return new NotesViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotesViewHolder holder, int position) {
        Note current = notes.get(position);
        holder.textView.setText(current.getContents());
        holder.containerView.setTag(current);
    }


    @Override
    public int getItemCount() {
        return notes.size();
    }

}

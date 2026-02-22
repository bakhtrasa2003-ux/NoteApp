package com.example.notetry2;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

//public class NoteAppAdapter extends RecyclerView.Adapter<NoteAppAdapter.NoteViewHolder> {
//
//    private Context context;
//    private List<Note> noteList;
//
//    public NoteAppAdapter(Context context, List<Note> noteList) {
//        this.context = context;
//        this.noteList = noteList;
//    }
//
//    @NonNull
//    @Override
//    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(context).inflate(R.layout.note_item, parent,false);
//        return new NoteViewHolder(view);
//    }
//
//
//@Override
//public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
//    Note note = noteList.get(position);
//    holder.title.setText(note.getTitle());
//    holder.content.setText(note.getContent());
//    holder.content.setMaxLines(3);
//
//    holder.itemView.setOnClickListener(v -> {
//        Intent intent = new Intent(v.getContext(), NoteDetail.class);
//        intent.putExtra("noteId", note.getId());
//        v.getContext().startActivity(intent);
//    });
//    holder.menuMore.setOnClickListener(v -> {
//        PopupMenu popup = new PopupMenu(v.getContext(), holder.menuMore);
//        popup.inflate(R.menu.note_menu);
//
//        popup.setOnMenuItemClickListener(item -> {
//            int id = item.getItemId();
//
//            if (id == R.id.menu_delete) {
//                deleteNote(holder.getAdapterPosition());
//                return true;
//            }
//            if (id == R.id.menu_edit) {
//                listener.onNoteClick(noteList.get(holder.getAdapterPosition()));
//                return true;
//            }
//            return false;
//        });
//
//        popup.show();
//    });
//
//
//}
//
//  class NoteViewHolder extends RecyclerView.ViewHolder {
//        TextView title, content;
//
//        ImageView menuMore;
//
//        public NoteViewHolder(@NonNull View itemView) {
//            super(itemView);
//            title = itemView.findViewById(R.id.noteTitle);
//            content = itemView.findViewById(R.id.notePreview);
//            menuMore = itemView.findViewById(R.id.menuMore);
//        }
//    }
//
//    @Override
//    public int getItemCount() {
//        return noteList.size();
//    }
//    private void deleteNote(int position) {
//        Note note = noteList.get(position);
//
//        DB_Helper db = new DB_Helper(context);
//        db.deleteNote(note.getId());
//
//        noteList.remove(position);
//        notifyItemRemoved(position);
//        notifyItemRangeChanged(position, noteList.size());
//    }
//
//
//
//}
public class NoteAppAdapter extends RecyclerView.Adapter<NoteAppAdapter.NoteViewHolder> {

    private Context context;
    private List<Note> noteList;
    private OnNoteClickListener listener;

    // Listener Interface (for Edit action)
    public interface OnNoteClickListener {
        void onNoteClick(Note note);
    }

    public NoteAppAdapter(Context context, List<Note> noteList, OnNoteClickListener listener) {
        this.context = context;
        this.noteList = noteList;
        this.listener = listener;
    }
    

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.note_item, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = noteList.get(position);

        holder.title.setText(note.getTitle());
        holder.content.setText(note.getContent());
        holder.content.setMaxLines(3);


        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), NoteDetail.class);
            intent.putExtra("noteId", note.getId());
            v.getContext().startActivity(intent);
        });

        holder.menuMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), holder.menuMore);
            popup.inflate(R.menu.note_menu);

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();

                if (id == R.id.menu_delete) {
                    deleteNote(holder.getAdapterPosition());
                    return true;
                }

                if (id == R.id.menu_edit) {
                    listener.onNoteClick(noteList.get(holder.getAdapterPosition()));
                    return true;
                }

                return false;
            });

            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    private void deleteNote(int position) {
        Note note = noteList.get(position);

        DB_Helper db = new DB_Helper(context);
        db.deleteNote(note.getId());

        noteList.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, noteList.size());
    }

    class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView title, content;
        ImageView menuMore;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.noteTitle);
            content = itemView.findViewById(R.id.notePreview);
            menuMore = itemView.findViewById(R.id.menuMore);
        }
    }
}


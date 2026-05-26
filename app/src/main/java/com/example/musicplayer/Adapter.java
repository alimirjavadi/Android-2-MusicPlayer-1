package com.example.musicplayer;

import android.app.AlertDialog;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class Adapter extends RecyclerView.Adapter<Adapter.viewholder> {

    String[] names;
    int[] ids;
    int[] songResId;

    public Adapter() {
        MusicListItems musicListItems = new MusicListItems();
        names = musicListItems.getName();
        ids = musicListItems.getAvatar();
        songResId = musicListItems.getSongResId();
    }

    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recyclerview_item, parent, false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        holder.setitems(names[position], ids[position], songResId[position]);
    }

    @Override
    public int getItemCount() {
        return names.length;
    }

    public static class viewholder extends RecyclerView.ViewHolder {

        private final ImageView imageView_item;
        private final TextView textView_item;
        private final TextView textView_btn;

        public viewholder(@NonNull View itemView) {
            super(itemView);
            imageView_item = itemView.findViewById(R.id.imageView_item);
            textView_item = itemView.findViewById(R.id.textView_item);
            textView_btn = itemView.findViewById(R.id.textView_btn);
        }

        public void setitems(String name, int imageid, int songResId) {
            textView_item.setText(name);
            imageView_item.setImageResource(imageid);

            textView_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showMusicPlayerDialog(view, name, songResId);
                }
            });
        }

        private void showMusicPlayerDialog(View view, String songName, int songResId) {
            AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
            View dialogView = LayoutInflater.from(view.getContext()).inflate(R.layout.dialog_player, null);
            builder.setView(dialogView);
            builder.setCancelable(true);

            AlertDialog dialog = builder.create();
            dialog.show();

            TextView songNameTv = dialogView.findViewById(R.id.song_name);
            SeekBar seekBar = dialogView.findViewById(R.id.seekbar);
            ImageView btnPlay = dialogView.findViewById(R.id.btn_play);

            songNameTv.setText(songName);

            MediaPlayer mediaPlayer = MediaPlayer.create(view.getContext(), songResId);
            seekBar.setMax(mediaPlayer.getDuration());

            Handler handler = new Handler();
            Runnable runnable = new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer.isPlaying()) {
                        seekBar.setProgress(mediaPlayer.getCurrentPosition());
                    }
                    handler.postDelayed(this, 200);
                }
            };

            final boolean[] isPlaying = {false};

            btnPlay.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!isPlaying[0]) {
                        mediaPlayer.start();
                        isPlaying[0] = true;
                        btnPlay.setImageResource(R.drawable.pause);
                        handler.post(runnable);
                    } else {
                        mediaPlayer.pause();
                        isPlaying[0] = false;
                        btnPlay.setImageResource(R.drawable.play);
                        handler.removeCallbacks(runnable);
                    }
                }
            });

            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (fromUser && mediaPlayer != null) {
                        mediaPlayer.seekTo(progress);
                    }
                }
                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }
                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });

            dialog.setOnDismissListener(dialogInterface -> {
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                    }
                    mediaPlayer.release();
                }
                handler.removeCallbacks(runnable);
            });
        }
    }
}
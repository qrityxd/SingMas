package com.example.piosenkisklep;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.util.Log;

public class PreviewPlayer {
    private static final String TAG = "PreviewPlayer";
    private MediaPlayer mediaPlayer;
    private OnStateChangedListener listener;

    public interface OnStateChangedListener {
        void onPlaying();
        void onStopped();
    }

    public void play(Context context, String assetFileName, OnStateChangedListener listener) {
        stopInternal();
        this.listener = listener;

        try (AssetFileDescriptor afd = context.getAssets().openFd("music/" + assetFileName)) {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            mediaPlayer.prepare();
            mediaPlayer.setOnCompletionListener(mp -> {
                stopInternal();
                if (this.listener != null) {
                    this.listener.onStopped();
                }
            });
            mediaPlayer.start();
            if (this.listener != null) {
                this.listener.onPlaying();
            }
        } catch (Exception e) {
            Log.e(TAG, "Error playing preview", e);
            stopInternal();
            if (this.listener != null) {
                this.listener.onStopped();
            }
        }
    }

    private void stopInternal() {
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (Exception ignored) {}
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    public void stop() {
        stopInternal();
        if (listener != null) {
            listener.onStopped();
            listener = null;
        }
    }
}

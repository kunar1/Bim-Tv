package com.droidtech.barbadoslive;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

public class MainActivity extends Activity {
    // Public CBC TV8 Barbados HLS stream listed by IPTV-ORG / public directory.
    private static final String BARBADOS_STREAM_URL = "https://1740288887.rsc.cdn77.org/1740288887/index.m3u8";

    private ExoPlayer player;
    private PlayerView playerView;
    private LinearLayout menuLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF08111F);

        playerView = new PlayerView(this);
        playerView.setVisibility(View.GONE);
        playerView.setUseController(true);
        root.addView(playerView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        menuLayout = new LinearLayout(this);
        menuLayout.setOrientation(LinearLayout.VERTICAL);
        menuLayout.setGravity(Gravity.CENTER);
        menuLayout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Barbados Live Stream");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 30);
        menuLayout.addView(title);

        Button playButton = new Button(this);
        playButton.setText("Select Barbados Live Stream");
        playButton.setTextSize(18);
        playButton.setAllCaps(false);
        playButton.setPadding(20, 20, 20, 20);
        playButton.setOnClickListener(v -> startBarbadosStream());
        menuLayout.addView(playButton, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView note = new TextView(this);
        note.setText("CBC TV8 Barbados");
        note.setTextColor(0xFFB6C4D6);
        note.setTextSize(14);
        note.setGravity(Gravity.CENTER);
        note.setPadding(0, 22, 0, 0);
        menuLayout.addView(note);

        root.addView(menuLayout, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        setContentView(root);
    }

    private void startBarbadosStream() {
        menuLayout.setVisibility(View.GONE);
        playerView.setVisibility(View.VISIBLE);

        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        MediaItem mediaItem = new MediaItem.Builder()
                .setUri(Uri.parse(BARBADOS_STREAM_URL))
                .setMimeType(MimeTypes.APPLICATION_M3U8)
                .build();

        player.setMediaItem(mediaItem);
        player.prepare();
        player.play();
    }

    @Override
    protected void onStop() {
        super.onStop();
        releasePlayer();
    }

    private void releasePlayer() {
        if (player != null) {
            player.release();
            player = null;
        }
    }
}

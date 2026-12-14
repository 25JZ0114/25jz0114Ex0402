package jp.ac.jec.jz.jz250114.ex0402; // ← ご自身のパッケージ名に合わせてください

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // 選択中の曲名（未選択時は空文字）
    private String selectedSong = "";
    // 再生中かどうかのフラグ（true: 再生中, false: 停止/一時停止中）
    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnPlayPause = findViewById(R.id.btnPlayPause);
        TextView tvSelectedSong = findViewById(R.id.tvSelectedSong);
        ListView lvSongs = findViewById(R.id.lvSongs);

        // strings.xml の文字列配列からリストを作成してセット
        String[] songs = getResources().getStringArray(R.array.song_list);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                songs
        );
        lvSongs.setAdapter(adapter);

        // 曲リストの項目をタップしたときの処理
        lvSongs.setOnItemClickListener((parent, view, position, id) -> {
            selectedSong = (String) parent.getItemAtPosition(position);
            tvSelectedSong.setText(selectedSong);

            // 再生状態にしてボタン表示を「||」に変更
            isPlaying = true;
            btnPlayPause.setText(getString(R.string.btn_pause));

            // トーストを短時間で表示
            String msg = getString(R.string.msg_play_song, selectedSong);
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });

        // 再生・一時停止ボタンをタップしたときの処理
        btnPlayPause.setOnClickListener(v -> {
            // 曲が選択されていない場合
            if (selectedSong.isEmpty()) {
                Toast.makeText(this, getString(R.string.msg_select_song), Toast.LENGTH_SHORT).show();
                return;
            }

            if (isPlaying) {
                // 再生中 → 一時停止（▶）に切り替え
                isPlaying = false;
                btnPlayPause.setText(getString(R.string.btn_play));
                Toast.makeText(this, getString(R.string.msg_pause_song), Toast.LENGTH_SHORT).show();
            } else {
                // 一時停止中 → 再生（||）に切り替え
                isPlaying = true;
                btnPlayPause.setText(getString(R.string.btn_pause));
                String msg = getString(R.string.msg_play_song, selectedSong);
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });
    }
}

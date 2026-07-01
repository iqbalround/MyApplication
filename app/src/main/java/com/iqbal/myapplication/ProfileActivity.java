package com.iqbal.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        imageView = findViewById(R.id.imageviewId);
        textView = findViewById(R.id.image_text_view_Id);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            String name = bundle.getString("name");
            showDetails(name);
        }
    }

    private void showDetails(String name) {
        if ("bangladesh".equals(name)) {
            imageView.setImageResource(R.drawable.bangladesh_map);
            textView.setText(R.string.bangladesh_textView_id);

        } else if ("india".equals(name)) {
            imageView.setImageResource(R.drawable.india_map);
            textView.setText(R.string.india_textView_id);

        } else if ("pakistan".equals(name)) {
            imageView.setImageResource(R.drawable.pakistan_map);
            textView.setText(R.string.pakistan_textView_id);
        }
    }
}

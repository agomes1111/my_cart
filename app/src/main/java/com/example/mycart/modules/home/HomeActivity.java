package com.example.mycart.modules.home;

import static android.view.View.GONE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mycart.R;

public class HomeActivity extends AppCompatActivity {

    private LinearLayout listContainer;
    private ImageView listIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        listContainer = findViewById(R.id.my_list_container);
        listIcon = listContainer.findViewById(R.id.my_list_icon);
        listIcon.setVisibility(GONE);

        LayoutInflater lI = getLayoutInflater();

        View child = lI.inflate(R.layout.base_list_item, listContainer, false);
        listContainer.addView(child);

        child = lI.inflate(R.layout.base_list_item, listContainer, false);
        listContainer.addView(child);

        child = lI.inflate(R.layout.base_list_item, listContainer, false);
        listContainer.addView(child);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
}
package com.example.foodiefood;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;

public class HelpSupportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_help_support);

        ImageView btnBack = findViewById(R.id.btnBackHelp);
        MaterialButton btnEmailUs = findViewById(R.id.btnEmailUs);
        MaterialButton btnCallUs = findViewById(R.id.btnCallUs);
        MaterialButton btnContactSupportBottom = findViewById(R.id.btnContactSupportBottom);

        btnBack.setOnClickListener(v -> finish());

        // Contact Actions
        btnEmailUs.setOnClickListener(v -> openEmailClient());
        btnContactSupportBottom.setOnClickListener(v -> openEmailClient());
        btnCallUs.setOnClickListener(v -> openPhoneDialer());

        // Expandable FAQs
        setupFaqToggle(R.id.cardFaq1, R.id.tvAnswerFaq1, R.id.chevronFaq1);
        setupFaqToggle(R.id.cardFaq2, R.id.tvAnswerFaq2, R.id.chevronFaq2);
        setupFaqToggle(R.id.cardFaq3, R.id.tvAnswerFaq3, R.id.chevronFaq3);
        setupFaqToggle(R.id.cardFaq4, R.id.tvAnswerFaq4, R.id.chevronFaq4);
        setupFaqToggle(R.id.cardFaq5, R.id.tvAnswerFaq5, R.id.chevronFaq5);
        setupFaqToggle(R.id.cardFaq6, R.id.tvAnswerFaq6, R.id.chevronFaq6);
    }

    private void setupFaqToggle(int cardId, int answerId, int chevronId) {
        View card = findViewById(cardId);
        TextView tvAnswer = findViewById(answerId);
        ImageView chevron = findViewById(chevronId);

        if (card != null && tvAnswer != null && chevron != null) {
            card.setOnClickListener(v -> {
                if (tvAnswer.getVisibility() == View.VISIBLE) {
                    tvAnswer.setVisibility(View.GONE);
                    chevron.animate().rotation(0f).setDuration(200).start();
                } else {
                    tvAnswer.setVisibility(View.VISIBLE);
                    chevron.animate().rotation(180f).setDuration(200).start();
                }
            });
        }
    }

    private void openEmailClient() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:support@foodiefood.com"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Foodie Food Support Request");
        try {
            startActivity(Intent.createChooser(intent, "Send Email"));
        } catch (Exception e) {
            Toast.makeText(this, "No email client found", Toast.LENGTH_SHORT).show();
        }
    }

    private void openPhoneDialer() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:+9118001234567"));
        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open phone dialer", Toast.LENGTH_SHORT).show();
        }
    }
}

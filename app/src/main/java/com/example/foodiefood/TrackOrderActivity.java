package com.example.foodiefood;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.CartItem;
import com.example.foodiefood.models.Order;

import java.util.List;

public class TrackOrderActivity extends AppCompatActivity {

    private TextView tvTrackOrderId, tvTrackOrderDate, tvTrackOrderAddress, tvTrackItemCount, tvTrackGrandTotal;
    private TextView tvStage1Title, tvStage2Title, tvStage3Title, tvStage4Title, tvStage5Title;
    private View dot1, dot2, dot3, dot4, dot5;
    private View line1, line2, line3, line4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_track_order);

        ImageView btnBackTrack = findViewById(R.id.btnBackTrack);
        tvTrackOrderId = findViewById(R.id.tvTrackOrderId);
        tvTrackOrderDate = findViewById(R.id.tvTrackOrderDate);
        tvTrackOrderAddress = findViewById(R.id.tvTrackOrderAddress);
        tvTrackItemCount = findViewById(R.id.tvTrackItemCount);
        tvTrackGrandTotal = findViewById(R.id.tvTrackGrandTotal);

        tvStage1Title = findViewById(R.id.tvStage1Title);
        tvStage2Title = findViewById(R.id.tvStage2Title);
        tvStage3Title = findViewById(R.id.tvStage3Title);
        tvStage4Title = findViewById(R.id.tvStage4Title);
        tvStage5Title = findViewById(R.id.tvStage5Title);

        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);
        dot4 = findViewById(R.id.dot4);
        dot5 = findViewById(R.id.dot5);

        line1 = findViewById(R.id.line1);
        line2 = findViewById(R.id.line2);
        line3 = findViewById(R.id.line3);
        line4 = findViewById(R.id.line4);

        btnBackTrack.setOnClickListener(v -> finish());

        // Get Order object from Intent
        Order order = (Order) getIntent().getSerializableExtra("ORDER_OBJECT");
        if (order != null) {
            tvTrackOrderId.setText("Order ID: " + order.getOrderId());
            tvTrackOrderDate.setText(order.getDateTime());
            tvTrackOrderAddress.setText(order.getAddress());
            tvTrackGrandTotal.setText(String.format("₹%.0f", order.getGrandTotal()));

            int itemCount = 0;
            List<CartItem> items = order.getItems();
            if (items != null) {
                for (CartItem ci : items) {
                    itemCount += ci.getQuantity();
                }
            }
            tvTrackItemCount.setText(itemCount + " Items in order");
        } else {
            tvTrackOrderId.setText("Order ID: #FF8492");
            tvTrackOrderDate.setText("Today, 02:45 PM");
            tvTrackOrderAddress.setText("123 Food Street, Gourmet City");
            tvTrackItemCount.setText("2 Items in order");
            tvTrackGrandTotal.setText("₹438");
        }

        // Highlight current timeline stage (e.g. Stage 3: Preparing Your Food)
        updateTimeline(3);
    }

    private void updateTimeline(int currentStage) {
        int orangeColor = ContextCompat.getColor(this, R.color.dark_orange);
        int grayColor = ContextCompat.getColor(this, android.R.color.darker_gray);
        int blackColor = ContextCompat.getColor(this, R.color.black);

        TextView[] stages = {tvStage1Title, tvStage2Title, tvStage3Title, tvStage4Title, tvStage5Title};
        View[] dots = {dot1, dot2, dot3, dot4, dot5};
        View[] lines = {line1, line2, line3, line4};

        for (int i = 0; i < 5; i++) {
            int stageNumber = i + 1;
            if (stageNumber <= currentStage) {
                // Completed or active stage
                stages[i].setTextColor(blackColor);
                dots[i].setBackgroundColor(orangeColor);
            } else {
                // Pending stage
                stages[i].setTextColor(grayColor);
                dots[i].setBackgroundColor(Color.parseColor("#E0E0E0"));
            }
        }

        for (int i = 0; i < 4; i++) {
            int lineStageNumber = i + 1;
            if (lineStageNumber < currentStage) {
                lines[i].setBackgroundColor(orangeColor);
            } else {
                lines[i].setBackgroundColor(Color.parseColor("#E0E0E0"));
            }
        }
    }
}

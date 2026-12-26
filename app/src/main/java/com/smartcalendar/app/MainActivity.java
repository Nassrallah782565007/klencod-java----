package com.smartcalendar.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.CalendarView;
import android.widget.Button;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    private TextView selectedDate;
    private CalendarView calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("التقويم الذكي");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(16, 30, 16, 30);
        title.setBackgroundColor(
            Color.parseColor("#1565C0")
        );

        layout.addView(title);

        selectedDate = new TextView(this);
        selectedDate.setTextSize(20);
        selectedDate.setGravity(Gravity.CENTER);
        selectedDate.setTextColor(Color.BLACK);
        selectedDate.setPadding(10, 30, 10, 20);

        SimpleDateFormat format =
            new SimpleDateFormat(
                "dd/MM/yyyy", Locale.getDefault()
            );

        selectedDate.setText(
            "التاريخ: " + format.format(new Date())
        );

        layout.addView(selectedDate);

        calendar = new CalendarView(this);
        layout.addView(calendar);

        calendar.setOnDateChangeListener(
            new CalendarView.OnDateChangeListener() {
                @Override
                public void onSelectedDayChange(
                    CalendarView view,
                    int year,
                    int month,
                    int day
                ) {
                    selectedDate.setText(
                        "التاريخ: " + day + "/" +
                        (month + 1) + "/" + year
                    );
                }
            }
        );

        Button today = new Button(this);
        today.setText("العودة إلى اليوم");
        today.setTextColor(Color.WHITE);
        today.setBackgroundColor(
            Color.parseColor("#1565C0")
        );

        today.setOnClickListener(
            new android.view.View.OnClickListener() {
                @Override
                public void onClick(
                    android.view.View v
                ) {
                    calendar.setDate(
                        System.currentTimeMillis()
                    );

                    SimpleDateFormat f =
                        new SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault()
                        );

                    selectedDate.setText(
                        "التاريخ: " +
                        f.format(new Date())
                    );
                }
            }
        );

        layout.addView(today);

        setContentView(layout);
    }
}
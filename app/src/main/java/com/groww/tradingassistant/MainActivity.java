
package com.groww.tradingassistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Groww Trading Assistant");
        title.setTextSize(24);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Chart Reader: Ready");
        status.setTextSize(18);
        status.setTextColor(Color.DKGRAY);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 40, 0, 40);

        TextView signal = new TextView(this);
        signal.setText("WAIT\n\nNo live market data connected");
        signal.setTextSize(22);
        signal.setTextColor(Color.GRAY);
        signal.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(status);
        layout.addView(signal);

        setContentView(layout);
    }
}

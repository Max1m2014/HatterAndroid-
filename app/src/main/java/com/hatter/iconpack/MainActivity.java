package com.hatter.iconpack;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView t = new TextView(this);
        int p = (int) (24 * getResources().getDisplayMetrics().density);
        t.setPadding(p, p, p, p);
        t.setTextSize(16);
        t.setText("Hatter Icons\n\nОткрой Good Lock → Theme Park → Значки → выбери «Hatter Icons».\n\nИконки: Hatter by Mibea (GPL-3.0).");
        setContentView(t);
    }
}

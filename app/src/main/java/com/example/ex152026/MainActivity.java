package com.example.ex152026;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText et1;
    EditText et2;
    TextView tv;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main, menu);

        return super.onCreateOptionsMenu(menu);
    }

    @Override
    protected void onCreate (Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv = findViewById(R.id.tv);
        }
    public boolean isValidDouble(String str) {
        if (str.isEmpty() || str.equals("-") || str.equals(".") || str.equals("-.")) {
            return false;
        }

        int startIndex = 0;
        if (str.charAt(0) == '-') {
            startIndex = 1;
        }

        boolean hasDot = false;
        for (int i = startIndex; i < str.length(); i++) {
            char c = str.charAt(i);

            if (c == '.') {
                if (hasDot) {
                    return false;
                }
                hasDot = true;
            } else if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
    public String formatResult(double num) {
        String sign = "";
        if (num < 0) {
            sign = "-";
        }

        String s = String.format("%.0f", Math.abs(num));

        if (s.length() <= 5) {
            return "" + num;
        }

        int power = s.length() - 5;
        String first5 = s.substring(0, 5);

        return sign + first5 + "*10^" + power;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuC) {
            et1.setText("");
            et2.setText("");
            tv.setText("");
            return true;
        }

        String Net1=et1.getText().toString();
        String Net2=et2.getText().toString();

        if (!isValidDouble(Net1) || !isValidDouble(Net2)) {
            tv.setText("not valid!");
            return true;
        }

        double b=Double.parseDouble(Net2);
        double a = Double.parseDouble(Net1);

        if (id == R.id.menuPlus) {
            tv.setText("" + (a + b));
            return true;
        }

        if (id == R.id.menuMinus) {
            tv.setText("" + (a - b));
            return true;
        }

        if (id == R.id.menuMultiply) {
            tv.setText("" + (a * b));
            return true;
        }

        if (id == R.id.menuDivision) {
            if (b == 0) {
                tv.setText("cant divide by 0!");
            } else {
                tv.setText("" + (a / b));
            }
            return true;
        }
        return false;
    }
}

package com.example.ex017;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

/**
 * Activity demonstrating five AlertDialog variations and background color changes.
 */
public class MainActivity extends AppCompatActivity {

    LinearLayout mainLayout;
    Random rnd = new Random();

    /**
     * Initializes the main layout reference.
     *
     * @param savedInstanceState saved activity state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mainLayout = findViewById(R.id.mainLayout);
    }

    /**
     * Opens a message-only AlertDialog.
     *
     * @param v clicked button view
     */
    public void openDialog1(View v) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setMessage("Message only");
        b.show();
    }

    /**
     * Opens a message AlertDialog with an icon.
     *
     * @param v clicked button view
     */
    public void openDialog2(View v) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Info");
        b.setIcon(android.R.drawable.ic_dialog_info);
        b.setMessage("Message with icon");
        b.show();
    }

    /**
     * Opens a message AlertDialog with an icon and a close button.
     *
     * @param v clicked button view
     */
    public void openDialog3(View v) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Info");
        b.setIcon(android.R.drawable.ic_dialog_info);
        b.setMessage("Message with icon and close");
        b.setPositiveButton("Close", null);
        b.show();
    }

    /**
     * Opens an AlertDialog with random background color and close buttons.
     *
     * @param v clicked button view
     */
    public void openDialog4(View v) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setMessage("Change background");
        b.setPositiveButton("Random color", (d, w) -> setRandomColor());
        b.setNegativeButton("Close", null);
        b.show();
    }

    /**
     * Opens an AlertDialog with random color, white reset, and close buttons.
     *
     * @param v clicked button view
     */
    public void openDialog5(View v) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setMessage("Background options");
        b.setPositiveButton("Random color", (d, w) -> setRandomColor());
        b.setNeutralButton("White", (d, w) -> mainLayout.setBackgroundColor(Color.WHITE));
        b.setNegativeButton("Close", null);
        b.show();
    }

    /**
     * Applies a random RGB color to the main layout.
     */
    private void setRandomColor() {
        int c = Color.rgb(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
        mainLayout.setBackgroundColor(c);
    }
}
package com.example.a20_28;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editTotal, editAttended;
    Button btnCheck;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTotal = findViewById(R.id.editTotal);
        editAttended = findViewById(R.id.editAttended);
        btnCheck = findViewById(R.id.btnCheck);
        textResult = findViewById(R.id.textResult);

        btnCheck.setOnClickListener(v -> checkAttendance());
    }

    private void checkAttendance() {
        String totalStr = editTotal.getText().toString().trim();
        String attendedStr = editAttended.getText().toString().trim();

        if (totalStr.isEmpty() || attendedStr.isEmpty()) {
            textResult.setText("Enter both values.");
            return;
        }

        int total = Integer.parseInt(totalStr);
        int attended = Integer.parseInt(attendedStr);

        if (attended > total || total <= 0) {
            textResult.setText("Invalid input values.");
            return;
        }

        double percent = (attended * 100.0) / total;
        String status;

        if (percent < 50) status = "Low Attendance";
        else if (percent < 75) status = "Average Attendance";
        else if (percent < 90) status = "Good Attendance";
        else status = "Excellent Attendance";

        textResult.setText(
                "Attendance: " + String.format("%.2f", percent) + "%\nStatus: " + status
        );
    }
}

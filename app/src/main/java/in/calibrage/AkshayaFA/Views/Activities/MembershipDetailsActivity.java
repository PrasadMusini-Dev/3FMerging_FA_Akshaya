package in.calibrage.AkshayaFA.Views.Activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.calibrage.AkshayaFA.Model.QuickPaySubscriptionModel;
import in.calibrage.AkshayaFA.R;

public class MembershipDetailsActivity extends AppCompatActivity {

    private TextView planName, validity, farmerCode, expiryDate, farmerName, contactNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_membership_details);

        planName = findViewById(R.id.planName);
        validity = findViewById(R.id.validityDays);
        expiryDate = findViewById(R.id.expiresDate);
        farmerName = findViewById(R.id.farmerName);
        contactNumber = findViewById(R.id.contact_number);
        farmerCode = findViewById(R.id.farmerCode);

        String data = getIntent().getStringExtra("subscriptionData");
        if (data != null) {
            QuickPaySubscriptionModel model = new Gson().fromJson(data, QuickPaySubscriptionModel.class);
            setData(model);
        }
    }

    private void setData(QuickPaySubscriptionModel model) {
        planName.setText(model.getPlanName());
        validity.setText(model.getValidityDays() + " days");
//        expiryDate.setText(model.getExpiryDate().substring(0, 10)); // trims time
        expiryDate.setText(formatDate(model.getExpiryDate())); // changed line
        farmerName.setText(model.getFarmerName());
        contactNumber.setText(model.getContactNumber());
        farmerCode.setText(model.getFarmerCode());
    }
    private String formatDate(String inputDate) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
            Date date = inputFormat.parse(inputDate.substring(0, 10)); // trim time part
            return outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return inputDate; // fallback to original
        }
    }
}

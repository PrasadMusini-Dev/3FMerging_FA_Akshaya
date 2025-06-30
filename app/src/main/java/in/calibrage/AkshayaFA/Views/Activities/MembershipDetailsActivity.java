package in.calibrage.AkshayaFA.Views.Activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import in.calibrage.AkshayaFA.Model.QuickPaySubscriptionModel;
import in.calibrage.AkshayaFA.R;

public class MembershipDetailsActivity extends AppCompatActivity {

    private TextView planName, validity, costPerTon, expiryDate, farmerName, contactNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_membership_details);

        planName = findViewById(R.id.planName);
        validity = findViewById(R.id.validity);
        costPerTon = findViewById(R.id.costPerTon);
        expiryDate = findViewById(R.id.expiryDate);
        farmerName = findViewById(R.id.farmerName);
        contactNumber = findViewById(R.id.contactNumber);

        String data = getIntent().getStringExtra("subscriptionData");
        if (data != null) {
            QuickPaySubscriptionModel model = new Gson().fromJson(data, QuickPaySubscriptionModel.class);
            setData(model);
        }
    }

    private void setData(QuickPaySubscriptionModel model) {
        planName.setText("Plan Name: " + model.planName);
        validity.setText("Validity: " + model.validityDays + " days");
        costPerTon.setText("Cost/MT: ₹" + model.costPerMetricTon);
        expiryDate.setText("Expires On: " + model.expiryDate.substring(0, 10)); // trims time
        farmerName.setText("Farmer: " + model.farmerName);
        contactNumber.setText("Phone: " + model.contactNumber);
    }
}

package in.calibrage.AkshayaFA.Views.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import in.calibrage.AkshayaFA.R;

public class ChooseQuickpayoption extends AppCompatActivity {

    private ImageView backArrow;
    private Button button;
    LinearLayout membershipOption,requestOption;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_choose_quickpayoption);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupClickListeners();



    }

    private void initViews() {
        backArrow = findViewById(R.id.backArrow);
        button = findViewById(R.id.membershipDetailsButton);
        requestOption = findViewById(R.id.requestOption);
        membershipOption = findViewById(R.id.membershipOption);

    }

    private void setupClickListeners() {
        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseQuickpayoption.this, QuickpayPlans.class);
                startActivity(intent);
            }
        });
        requestOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseQuickpayoption.this, QuickPayActivity.class);
                startActivity(intent);
            }
        });

        membershipOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseQuickpayoption.this, MembershipPlanActivity.class);
                startActivity(intent);
            }
        });
    }

    }

package in.calibrage.AkshayaFA.Views.Activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import dmax.dialog.SpotsDialog;
import in.calibrage.AkshayaFA.Model.QuickPaySubscriptionModel;
import in.calibrage.AkshayaFA.Model.QuickPaySubscriptionResponse;
import in.calibrage.AkshayaFA.R;
import in.calibrage.AkshayaFA.common.BaseActivity;
import in.calibrage.AkshayaFA.service.APIConstantURL;
import in.calibrage.AkshayaFA.service.ApiService;
import in.calibrage.AkshayaFA.service.ServiceFactory;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;

public class ActiveMemberActivity extends BaseActivity {
    private Subscription mSubscription;
    private SpotsDialog mdilogue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_active_member);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent = new Intent(ActiveMemberActivity.this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        ImageView back = findViewById(R.id.backArrow);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActiveMemberActivity.this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        mdilogue = (SpotsDialog) new SpotsDialog.Builder()
                .setContext(this)
                .setTheme(R.style.Custom)
                .build();
        TextView membershipButton = findViewById(R.id.membershipButton);
        String farmerCode = getIntent().getStringExtra("farmerCode");

        membershipButton.setOnClickListener(v -> {
            fetchSubscriptionAndShowDetails(farmerCode); // Replace with real farmerCode
        });

    }

    public static boolean isDateValid(String expiryDateString) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
                LocalDate expiryDate = LocalDateTime.parse(expiryDateString, formatter).toLocalDate();
                LocalDate currentDate = LocalDate.now();

                return !expiryDate.isBefore(currentDate); // true if today or future
            }
        } catch (Exception e) {
            Log.d("www catch", e.toString());
            e.printStackTrace();
        }
        return false;
    }

//    public static boolean isDateValid(String expiryDateString) {
//       try {
//           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//           LocalDate expiryDate = LocalDate.parse(expiryDateString, formatter);
//           LocalDate currentDate = LocalDate.now();
//
//           if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//               return !expiryDate.isBefore(currentDate);
//           }
//       } catch (Exception e) {
//           Log.d("www catch", e.toString());
//           e.printStackTrace();
//       }
//       return false;
//    }

    private void fetchSubscriptionAndShowDetails(String farmerCode) {
        mdilogue.show();

        JsonObject requestObj = new JsonObject();
        requestObj.addProperty("farmerCode", farmerCode);
        requestObj.add("fromDate", null);
        requestObj.add("toDate", null);

        Log.d("www", APIConstantURL.checkQuickPaySubscription);
        Log.d("www", requestObj.toString());
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);
        mSubscription = service.checkQuickPaySubscription(requestObj)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Subscriber<QuickPaySubscriptionResponse>() {
                    @Override
                    public void onCompleted() {
                        mdilogue.dismiss();
                    }

                    @Override
                    public void onError(Throwable e) {
                        mdilogue.dismiss();
                        showDialog(ActiveMemberActivity.this, "Failed to load subscription details.");
                        Log.d("www", e.toString());
                    }

                    @Override
                    public void onNext(QuickPaySubscriptionResponse response) {
                        mdilogue.dismiss();
                        Log.d("www", "onNext called");
                        QuickPaySubscriptionModel mQuickPaySubscriptionModel = response.listResult.get(0);

                        boolean isValid = isDateValid(mQuickPaySubscriptionModel.getExpiryDate());
                        if (response != null && response.isSuccess && response.listResult != null && !response.listResult.isEmpty() && isValid) {
                            QuickPaySubscriptionModel model = response.listResult.get(0);

                            Intent intent = new Intent(ActiveMemberActivity.this, MembershipDetailsActivity.class);
                            intent.putExtra("subscriptionData", new Gson().toJson(model));
                            startActivity(intent);
                        } else {
                            showDialog(ActiveMemberActivity.this, "No active subscription found.");
                        }
                    }
                });
    }

}
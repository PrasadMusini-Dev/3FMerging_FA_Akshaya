package in.calibrage.AkshayaFA.Views.Activities;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import dmax.dialog.SpotsDialog;
import in.calibrage.AkshayaFA.Adapter.MembershipAdapter;
import in.calibrage.AkshayaFA.Model.BaseResponse;
import in.calibrage.AkshayaFA.Model.LoginResponse;
import in.calibrage.AkshayaFA.Model.MSGmodel;
import in.calibrage.AkshayaFA.Model.MembershipPlan;
import in.calibrage.AkshayaFA.Model.MembershipResponse;
import in.calibrage.AkshayaFA.Model.SubscriptionRequest;
import in.calibrage.AkshayaFA.Model.resGet3FInfo;
import in.calibrage.AkshayaFA.R;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import in.calibrage.AkshayaFA.common.BaseActivity;
import in.calibrage.AkshayaFA.localData.SharedPrefsData;
import in.calibrage.AkshayaFA.service.APIConstantURL;
import in.calibrage.AkshayaFA.service.ApiService;
import in.calibrage.AkshayaFA.service.ServiceFactory;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.adapter.rxjava.HttpException;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;

public class MembershipPlanActivity extends BaseActivity {
    private static final String TAG = MembershipPlanActivity.class.getSimpleName();
    private RecyclerView recyclerView;
    private Button subscribeButton;
    private MembershipPlan selectedPlan;
    private Subscription mSubscription;
    private SpotsDialog mdilogue ;
    String Farmer_code;
    private Integer User_id;
    LoginResponse created_user;
    TextView bottomDescription;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_membership_plan);

        recyclerView = findViewById(R.id.planRecyclerView);
        subscribeButton = findViewById(R.id.subscribeButton);
        bottomDescription= findViewById(R.id.bottomDescription);

        mdilogue = (SpotsDialog) new SpotsDialog.Builder()
                .setContext(this)
                .setTheme(R.style.Custom)
                .build();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        SharedPreferences pref = getSharedPreferences("FARMER", MODE_PRIVATE);
        Farmer_code = pref.getString("farmerid", "");
        fetchPlans();

        subscribeButton.setOnClickListener(v -> {
            if (selectedPlan != null) {
                Toast.makeText(this, "Selected: " + selectedPlan.planName, Toast.LENGTH_SHORT).show();
                if (isOnline())
                    subscribeToPlan(selectedPlan);
                else {
                    showDialog(MembershipPlanActivity.this, getResources().getString(R.string.Internet));

                }
                // Perform subscription action here
            } else {
                Toast.makeText(this, "Please select a plan", Toast.LENGTH_SHORT).show();
            }
        });
        ImageView back = findViewById(R.id.ivBack);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }

    private void subscribeToPlan(MembershipPlan selectedPlan) {
        if (selectedPlan == null) {
            showDialog(this, "Please select a membership plan");
            return;
        }

        mdilogue.show(); // loading dialog

        JsonObject requestObject = createSubscriptionRequest(selectedPlan);
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);

        mSubscription = service.addFarmerQuickPaySubscription(requestObject)
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Subscriber<BaseResponse>() {
                    @Override
                    public void onCompleted() {
                        mdilogue.dismiss();
                    }

                    @Override
                    public void onError(Throwable e) {
                        mdilogue.dismiss();
                        if (e instanceof HttpException) {
                            try {
                                String errorBody = ((HttpException) e).response().errorBody().string();
                                Log.e("Error", errorBody);
                            } catch (IOException ex) {
                                ex.printStackTrace();
                            }
                        }
                        showDialog(MembershipPlanActivity.this, "Something went wrong. Please try again.");
                    }

                    @Override
                    public void onNext(BaseResponse response) {
                        mdilogue.dismiss();
                        if (response.getIsSuccess()) {
                            List<MSGmodel> displayList = new ArrayList<>();
                            displayList.add(new MSGmodel(getString(R.string.selectedplanname), selectedPlan.planName));
                            displayList.add(new MSGmodel(getString(R.string.validitydays), selectedPlan.validityDays + ""));
                            displayList.add(new MSGmodel(getString(R.string.cost), selectedPlan.costPerMetricTon + ""));
                          //  validityDays  costPerMetricTon
                            showSuccessDialog(displayList, getResources().getString(R.string.success_sub));
                          //  showDialog(MembershipPlanActivity.this, "Subscription Successful!");
                        } else {
                            showDialog(MembershipPlanActivity.this, response.getEndUserMessage());
                        }
                    }
                });
    }

    private JsonObject createSubscriptionRequest(MembershipPlan selectedPlan) {
        SubscriptionRequest model = new SubscriptionRequest();
        created_user = SharedPrefsData.getCreatedUser(MembershipPlanActivity.this);

        User_id= created_user.getResult().getUserInfos().getId();
        model.setId(null);
        model.setFarmerCode(Farmer_code); // Replace with actual value
        model.setPlanId(selectedPlan.id);
        model.setValidityDays(selectedPlan.validityDays);
        model.setCostPerMetricTon(selectedPlan.costPerMetricTon);
        model.setIsActive(true);
        model.setCreatedByUserId(User_id); // replace with actual user ID
        model.setUpdatedByUserId(User_id); // replace with actual user ID

        String now = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
                .format(new Date());

        model.setCreatedDate(now);
        model.setUpdatedDate(now);

        return new Gson().toJsonTree(model).getAsJsonObject();
    }



    private void fetchPlans() {
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);
        mSubscription = service.getmembershipresponse(APIConstantURL.GetQuickPayMembershipPlans)
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread()).subscribe(new Subscriber<MembershipResponse>() {
                    @Override
                    public void onCompleted() {
                        mdilogue.cancel();
                    }

                    @Override
                    public void onError(Throwable e) {
                        mdilogue.cancel();
                        Log.d(TAG, "---- analysis ---->GetContactInfo -->> error -->> :" + e.getLocalizedMessage());
                        showDialog(MembershipPlanActivity.this, getString(R.string.server_error));
                    }

                    @Override
                    public void onNext(MembershipResponse response) {
                        if (response.isSuccess) {
                            List<MembershipPlan> planList = response.listResult;

                            MembershipAdapter adapter = new MembershipAdapter(planList, plan -> {
                                selectedPlan = plan;
                                bottomDescription.setText(plan.planName);
                            });

                            recyclerView.setAdapter(adapter);
                        }
                    }
//        ApiService service = ApiClient.getClient().create(ApiService.class);
//        service.getMembershipPlans().enqueue(new Callback<MembershipResponse>() {
//            @Override
//            public void onResponse(Call<MembershipResponse> call, Response<MembershipResponse> response) {
//                if (response.isSuccessful() && response.body() != null && response.body().isSuccess) {
//                    List<MembershipPlan> planList = response.body().listResult;
//
//                    MembershipAdapter adapter = new MembershipAdapter(planList, plan -> {
//                        selectedPlan = plan;
//                    });
//
//                    recyclerView.setAdapter(adapter);
//                }
//            }
//
//            @Override
//            public void onFailure(Call<MembershipResponse> call, Throwable t) {
//                Log.e("API Error", t.getMessage());
//            }
        });
    }
}

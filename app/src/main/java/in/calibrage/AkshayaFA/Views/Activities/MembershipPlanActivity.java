package in.calibrage.AkshayaFA.Views.Activities;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import dmax.dialog.SpotsDialog;
import in.calibrage.AkshayaFA.Adapter.MembershipAdapter;
import in.calibrage.AkshayaFA.Model.AddQuickPayOTP;
import in.calibrage.AkshayaFA.Model.BaseResponse;
import in.calibrage.AkshayaFA.Model.FarmerOtpResponceModel;
import in.calibrage.AkshayaFA.Model.LoginResponse;
import in.calibrage.AkshayaFA.Model.MSGmodel;
import in.calibrage.AkshayaFA.Model.MembershipPlan;
import in.calibrage.AkshayaFA.Model.MembershipResponse;
import in.calibrage.AkshayaFA.Model.QuickPayOTPres;
import in.calibrage.AkshayaFA.Model.ResQuickPayOTP;
import in.calibrage.AkshayaFA.Model.SubscriptionRequest;
import in.calibrage.AkshayaFA.Model.resGet3FInfo;
import in.calibrage.AkshayaFA.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import java.util.stream.Collectors;

import in.calibrage.AkshayaFA.common.BaseActivity;
import in.calibrage.AkshayaFA.common.PinEntryEditText;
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
    private Button subscribeButton, dialogButton;
    private MembershipPlan selectedPlan;
    private Subscription mSubscription;
    private SpotsDialog mdilogue;
    String Farmer_code;
    private Integer User_id;
    LoginResponse created_user;
    TextView bottomDescription, emptyTextView;
    CheckBox quickPayCheckBox;
    LinearLayout bottomDescriptionLayout;
    List<MembershipPlan> activePlans;
    private PinEntryEditText pinEntry;
    private FarmerOtpResponceModel catagoriesList;
    String farmer_full_name, Mobile_number, Farmername;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_membership_plan);

        recyclerView = findViewById(R.id.planRecyclerView);
        emptyTextView = findViewById(R.id.emptyTextView);
        subscribeButton = findViewById(R.id.subscribeButton);
        bottomDescription = findViewById(R.id.bottomDescription);
        bottomDescriptionLayout = findViewById(R.id.bottomDescriptionLayout);

        quickPayCheckBox = (CheckBox) findViewById(R.id.quickPayCheckBox);

        if (selectedPlan == null) {
            quickPayCheckBox.setChecked(false);
        } else {
            quickPayCheckBox.setChecked(true);
        }

        if (selectedPlan == null && !quickPayCheckBox.isChecked()) {
            Log.d("xxx", (selectedPlan == null) + " | " + (!quickPayCheckBox.isChecked()));
            setSubscribeBtnStyle(false);
        } else {
            setSubscribeBtnStyle(true);
        }

        mdilogue = (SpotsDialog) new SpotsDialog.Builder()
                .setContext(this)
                .setTheme(R.style.Custom)
                .build();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        SharedPreferences pref = getSharedPreferences("FARMER", MODE_PRIVATE);

        catagoriesList = SharedPrefsData.getCatagories(this);
        farmer_full_name = catagoriesList.getResult().getFarmerDetails().get(0).getFirstName() + " " + catagoriesList.getResult().getFarmerDetails().get(0).getMiddleName() + " " + catagoriesList.getResult().getFarmerDetails().get(0).getLastName();
        if (null != catagoriesList.getResult().getFarmerDetails().get(0).getMobileNumber()) {

            Mobile_number =catagoriesList.getResult().getFarmerDetails().get(0).getContactNumber()+"," +catagoriesList.getResult().getFarmerDetails().get(0).getMobileNumber();
        }else {
            Mobile_number = catagoriesList.getResult().getFarmerDetails().get(0).getContactNumber();
        }
        Farmername =farmer_full_name.replace("null", "");
        Farmer_code = pref.getString("farmerid", "");
        fetchPlans();

        subscribeButton.setOnClickListener(v -> {
            if (selectedPlan != null && quickPayCheckBox.isChecked()) {
                if (selectedPlan != null) {
                    if (quickPayCheckBox.isChecked()) {
                        if (isOnline()) {
                            // Initiate OTP api here
                            sendAndValidateOtp();

                        } else {
                            showDialog(MembershipPlanActivity.this, getResources().getString(R.string.Internet));
                        }
                    } else {
//                    Toast.makeText(this, "Please Accept the Terms and Conditions", Toast.LENGTH_SHORT).show();
                        showDialog(MembershipPlanActivity.this, "Please Accept the Terms and Conditions");
                    }
                    // Perform subscription action here
                } else {
//                Toast.makeText(this, "Please Select a Plan", Toast.LENGTH_SHORT).show();
                    showDialog(MembershipPlanActivity.this, "Please Select a Plan");
                }
            } else {

            }

        });
        ImageView back = findViewById(R.id.ivBack);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });


        quickPayCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (selectedPlan == null) {
                        // Prevent checking the box
                        buttonView.setChecked(false);
                        showDialog(MembershipPlanActivity.this, "Please Select a Plan");
                    } else {
                        // Proceed normally
                        buttonView.setChecked(true);
                        showCustomDialog();
                    }
                }


                if (selectedPlan != null && quickPayCheckBox.isChecked()) {
                    Log.d("xxx", (selectedPlan == null) + " | " + (!quickPayCheckBox.isChecked()));
                    setSubscribeBtnStyle(true);
                } else {
                    setSubscribeBtnStyle(false);
                }
            }
        });


//        quickPayCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                if (isChecked) {
//                    Dialog myDialog = new Dialog(MembershipPlanActivity.this);
//                    showCustomDialog();
//                }
//            }
//        });


    }

    private void sendAndValidateOtp() {
        AddQuickPayOTP();
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.signature_view);
        //dialog.setCancelable(false);
        dialog.setTitle("Title...");

        // set the custom dialog components - text, image and button
        TextView farmer_name = (TextView) dialog.findViewById(R.id.farmer_Code);
        pinEntry = dialog.findViewById(R.id.txt_pin_entry);

        farmer_name.setText("" + farmer_full_name.replace("null", ""));
        //  ImageView image = (ImageView) dialog.findViewById(R.id.image);
        // image.setImageResource(R.drawable.ic_launcher);

        dialogButton = (Button) dialog.findViewById(R.id.dialogButtonOK);
        // if button is clicked, close the custom dialog
        dialogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pinEntry.getText() != null & pinEntry.getText().toString().trim() != "" & !TextUtils.isEmpty(pinEntry.getText())) {
                    if (isOnline()){
                        IsQuickPayValid();

                        Toast.makeText(MembershipPlanActivity.this, "Entered OTP: "+ pinEntry.getText(), Toast.LENGTH_SHORT).show();
                    }
                    else {
                        showDialog(MembershipPlanActivity.this, getResources().getString(R.string.Internet));
                    }
                } else {
                    showDialog(MembershipPlanActivity.this, getResources().getString(R.string.ente_pin));
                    //pinEntry.setError("Please Enter Pin");
                }

                dialog.dismiss();
            }
        });

        dialog.show();
    }


    private void IsQuickPayValid() {
        mdilogue.show();
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);
        mSubscription = service.getquickpayotp(APIConstantURL.quickpay_otp + Farmer_code + "/" + pinEntry.getText().toString())
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread()).subscribe(new Subscriber<ResQuickPayOTP>() {
                    @Override
                    public void onCompleted() {
                        mdilogue.dismiss();
                    }

                    @Override
                    public void onError(Throwable e) {
                        if (e instanceof HttpException) {
                            ((HttpException) e).code();
                            ((HttpException) e).message();
                            ((HttpException) e).response().errorBody();
                            try {
                                ((HttpException) e).response().errorBody().string();
                            } catch (IOException e1) {
                                e1.printStackTrace();
                            }
                            e.printStackTrace();
                        }
                        mdilogue.dismiss();
                    }

                    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
                    @Override
                    public void onNext(ResQuickPayOTP resQuickPayOTP) {

                        if (resQuickPayOTP.getIsSuccess()) {
                            mdilogue.dismiss();
                            dialogButton.setEnabled(false);
                            Log.e("success==", resQuickPayOTP.getEndUserMessage());

                            subscribeToPlan(selectedPlan);
                        } else {
                            showDialog(MembershipPlanActivity.this, resQuickPayOTP.getEndUserMessage());
                        }
                    }
                });
    }

    private void AddQuickPayOTP() {
        mdilogue.show();
        JsonObject object = Getotpreq();
        Log.e("object==", object + "");
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);
        mSubscription = service.post_quickpayotp(object)
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Subscriber<QuickPayOTPres>() {

                    @Override
                    public void onCompleted() {
                        mdilogue.dismiss();
                    }

                    @Override
                    public void onError(Throwable e) {
                        if (e instanceof HttpException) {
                            ((HttpException) e).code();
                            ((HttpException) e).message();
                            ((HttpException) e).response().errorBody();
                            try {
                                ((HttpException) e).response().errorBody().string();
                            } catch (IOException e1) {
                                e1.printStackTrace();
                            }
                            e.printStackTrace();
                        }
                        mdilogue.dismiss();
                        showDialog(MembershipPlanActivity.this, getString(R.string.server_error));
                    }

                    @Override
                    public void onNext(QuickPayOTPres quickPayOTPres) {

                        if (quickPayOTPres.getIsSuccess()) {
                            Toast.makeText(MembershipPlanActivity.this, getString(R.string.otp_sent), Toast.LENGTH_SHORT).show();
                        } else {
                            showDialog(MembershipPlanActivity.this, getResources().getString(R.string.Invalid_details));
                        }
                    }
                });
    }

    private JsonObject Getotpreq() {
        AddQuickPayOTP requestModel = new AddQuickPayOTP();
        requestModel.setFarmerCode(Farmer_code);
        requestModel.setCreatedByUserId(User_id);
        requestModel.setFarmerName(Farmername);
        requestModel.setOtp(4);
        requestModel.setPhoneNumbers(Mobile_number);
        requestModel.setCreatedByUserId(38);
        Log.d("zzzzz", requestModel.toString());
        return new Gson().toJsonTree(requestModel).getAsJsonObject();
    }

    private void setSubscribeBtnStyle(boolean value) {
        if (value) {
            subscribeButton.setBackgroundResource(R.drawable.button_bg);

            subscribeButton.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));

        } else {
            subscribeButton.setBackgroundResource(R.drawable.custom_btn_style);

            subscribeButton.setTextColor(ContextCompat.getColor(this, R.color.text_dark_gray));

        }
    }

    private void showCustomDialog() {
        final Dialog dialog = new Dialog(this);
        // Include dialog.xml file
        dialog.setContentView(R.layout.loan_dialog);
        // Set dialog title
        dialog.setTitle("Custom Dialog");

        TextView ok = (TextView) dialog.findViewById(R.id.ok);

        TextView getTerms = (TextView) dialog.findViewById(R.id.txtclose);
        EditText content = (EditText) dialog.findViewById(R.id.measurement);
        content.setText(R.string.quickpay_terms_and_conditions);

        dialog.show();
        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        getTerms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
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
                            displayList.add(new MSGmodel(getString(R.string.selectedplanname), selectedPlan.getPlanName()));
                            displayList.add(new MSGmodel(getString(R.string.validitydays), selectedPlan.getValidityDays() + ""));
                            displayList.add(new MSGmodel(getString(R.string.cost), selectedPlan.getCostPerMetricTon() + ""));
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

        User_id = created_user.getResult().getUserInfos().getId();
        model.setId(null);
        model.setFarmerCode(Farmer_code); // Replace with actual value
        model.setPlanId(selectedPlan.getId());
        model.setValidityDays(selectedPlan.getValidityDays());
        model.setCostPerMetricTon(selectedPlan.getCostPerMetricTon());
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

                    /*                    @Override
                                        public void onNext(MembershipResponse response) {
                                            if (response.isSuccess) {
                                                List<MembershipPlan> planList = response.listResult;

                                                MembershipAdapter adapter = new MembershipAdapter(planList, plan -> {
                                                    selectedPlan = plan;
                                                    bottomDescription.setText(plan.planName);
                                                });

                                                recyclerView.setAdapter(adapter);
                                            }
                                        }*/
                    @Override
                    public void onNext(MembershipResponse response) {
                        if (response.isSuccess) {
                            List<MembershipPlan> planList = response.listResult;

                            activePlans = new ArrayList<>();

                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                                activePlans = planList.stream()
                                        .filter(p -> Boolean.TRUE.equals(p.getIsActive()))
                                        .collect(Collectors.toList());
                            } else {
                                activePlans = new ArrayList<>();
                                for (MembershipPlan p : planList) {
                                    if (Boolean.TRUE.equals(p.getIsActive())) {
                                        activePlans.add(p);
                                    }
                                }
                            }

                            if (activePlans.isEmpty()) {
                                // Show empty message
                                recyclerView.setVisibility(View.GONE);
                                bottomDescriptionLayout.setVisibility(View.GONE);
                                emptyTextView.setVisibility(View.VISIBLE);
                                emptyTextView.setText("No Membership Plans Found");
                            } else {
                                // Show data in recycler
                                recyclerView.setVisibility(View.VISIBLE);
                                bottomDescriptionLayout.setVisibility(View.VISIBLE);
                                emptyTextView.setVisibility(View.GONE);

                                MembershipAdapter adapter = new MembershipAdapter(activePlans, plan -> {
                                    selectedPlan = plan;
                                    bottomDescription.setText(plan.getPlanName());
                                });

                                recyclerView.setAdapter(adapter);
                            }
                        } else {
                            recyclerView.setVisibility(View.GONE);
                            bottomDescriptionLayout.setVisibility(View.GONE);
                            emptyTextView.setVisibility(View.VISIBLE);
                            emptyTextView.setText("No Membership Plans Found");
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

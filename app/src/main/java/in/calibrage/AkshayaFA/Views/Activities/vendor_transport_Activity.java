package in.calibrage.AkshayaFA.Views.Activities;

import static in.calibrage.AkshayaFA.common.CommonUtil.updateResources;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import dmax.dialog.SpotsDialog;
import in.calibrage.AkshayaFA.Adapter.LabourTermsNCondtionsAdapter;
import in.calibrage.AkshayaFA.Model.LobourResponse;
import in.calibrage.AkshayaFA.Model.LoginResponse;
import in.calibrage.AkshayaFA.Model.MSGmodel;
import in.calibrage.AkshayaFA.Model.TransportvendorRequest;
import in.calibrage.AkshayaFA.Model.VendorTransportRatesModel;
import in.calibrage.AkshayaFA.R;
import in.calibrage.AkshayaFA.common.BaseActivity;
import in.calibrage.AkshayaFA.common.MultiSelectionSpinner;
import in.calibrage.AkshayaFA.localData.SharedPrefsData;
import in.calibrage.AkshayaFA.service.APIConstantURL;
import in.calibrage.AkshayaFA.service.ApiService;
import in.calibrage.AkshayaFA.service.ServiceFactory;
import retrofit2.adapter.rxjava.HttpException;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;

public class vendor_transport_Activity extends BaseActivity implements DatePickerDialog.OnDateSetListener {

    VendorTransportRatesModel mVendorTransportRatesModel;
    Calendar myCalendar;
    EditText edittext;
    int day, year, month;
    String Farmer_code;
    Spinner labourSpinner;
    private ProgressDialog dialog;
    public static String TAG = "LabourActivity";
    ArrayList<String> listdata = new ArrayList<String>();
    MultiSelectionSpinner multiSelectionSpinner;
    EditText pref_date;
    static double totalConveyanceFee;
    static double totalFFBTransportCost = 0;

    DecimalFormat df = new DecimalFormat("######0.00");

    TextView terms, status_text, prun_amount, harv_amount, un_amount, un2_amount, yop;
    String seleced_Duration;
    int discount;
    RelativeLayout amount_Label, harv_amount_label, un_amount_label, un2_amount_label;
    private Subscription mSubscription;
    TextView ok, getTerms, head_text, service_charge;
    TextView Age, InterCrop, id_plot, area, landMark, cluster_name;
    TextView tvTransportFixedRate, tvRate, tvReceivedQty, tvTotalTransportCost, tvTotalFFBTransportCost, tvConveyanceFee, tvTotalConveyanceFee, tvNetTransporterPayment;
    RecyclerView terms_recycle, discount_recycle;
    Button button_submit;
    private SpotsDialog mdilogue;
    CheckBox checkbox, check_box;
    RelativeLayout checkpole;
    String currentDate;
    String plot_id, interCrops, location, clustername, farmerCode, farmerName, plotMandal, plotState, plotDistrict, landmarkCode, reformattedDate, status, plantationdate,
            finalAmount, plantation_date;
    EditText expquantatity;
    Integer statusTypeId;
    double plot_Age, plotarea;
    DecimalFormat dec = new DecimalFormat("####0.00");
    ImageView backImg, home_btn;
    SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat output = new SimpleDateFormat("dd/MM/yyyy");
    LinearLayout discount_label, transportRatesLayout;
    TextView discount_percentage, harv_d_amount, pru_d_amount;
    DatePickerDialog datePickerDialog;
    LoginResponse created_user;
    private Integer User_id;
    String Farmer_name, statecode, statename;
    int Year, Month, Day, Hour, Minute, clusterId;
    Calendar calendar;
    boolean ownPole = false;
    int diff, zoneId;
    CheckBox quickPayCheckBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final int langID = SharedPrefsData.getInstance(this).getIntFromSharedPrefs("lang");

        if (langID == 2)
            updateResources(this, "te");
        else if (langID == 3)
            updateResources(this, "kan");
        else
            updateResources(this, "en-US");
        setContentView(R.layout.activity_vendor_transport);


        if (isOnline()) {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                zoneId = extras.getInt("zoneId");
                plot_id = extras.getString("plotid");
                plot_Age = extras.getDouble("plotAge", 0.00);
                plotarea = extras.getDouble("plotarea", 0.00);
                Log.e("plot_Age===", plot_Age + "");
                location = extras.getString("plotVillage");
                farmerCode = extras.getString("farmerCode");
                farmerName = extras.getString("farmerName");
                landmarkCode = extras.getString("landMark");
                plotMandal = extras.getString("plotMandal");
                plotState = extras.getString("plotState");
                plotDistrict = extras.getString("plotDistrict");
                clustername = extras.getString("cluster_name");
                plantationdate = extras.getString("date_of_plandation");
                status = extras.getString("status");
                interCrops = extras.getString("interCrop");
                statusTypeId = extras.getInt("statusTypeId");
                clusterId = extras.getInt("cluster_Id");
                statename = extras.getString("statename");
                statecode = extras.getString("statecode");
            }
            //  GetInterCropByPlotCode();
            intview();
            setViews();
            SharedPreferences pref = getSharedPreferences("FARMER", MODE_PRIVATE);
            Farmer_code = pref.getString("farmerid", "");       // Saving string data of your editext
        } else {
            showDialog(vendor_transport_Activity.this, getResources().getString(R.string.Internet));
            //Toast.makeText(LoginActivity.this, "Please Check Internet Connection ", Toast.LENGTH_SHORT).show();
        }

        // GetCropMaintenanceHistoryDetailsByCode();


    }

    private void setViews() {

        backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        home_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               /* Intent intent =new Intent(getApplicationContext(),HomeActivity.class);
                startActivity(intent);*/
                Intent intent = new Intent(vendor_transport_Activity.this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });

        expquantatity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Not needed
            }

            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString().trim();

                if (!input.isEmpty() && !input.equals("0")) {
                    transportRatesLayout.setVisibility(View.VISIBLE);
                    // set transport rates - mVendorTransportRatesModel
                    String quantityStr = expquantatity.getText().toString();
                    Double quantity = null;

                    if (!quantityStr.isEmpty()) {
                        try {
                            quantity = Double.parseDouble(quantityStr);
                        } catch (NumberFormatException e) {
                            quantity = null; // or handle the error as needed
                        }
                    }

                    Log.e("xxx", (quantity != null) + " | " + (mVendorTransportRatesModel != null));

                    if (quantity != null && mVendorTransportRatesModel != null) {
                        tvTransportFixedRate.setText(String.format("%.2f", mVendorTransportRatesModel.getRequestRate()));
                        tvRate.setText(String.format("%.2f", mVendorTransportRatesModel.getRate()));
                        tvReceivedQty.setText(String.format("%.2f", quantity));

                        tvTotalTransportCost.setText(calculateTransportCost(mVendorTransportRatesModel.getRate(), quantity));
                        tvTotalFFBTransportCost.setText(calculateFFBTransportCost(mVendorTransportRatesModel.getRate(), mVendorTransportRatesModel.getRequestRate(), quantity));
//                        tvConveyanceFee.setText(String.format("%.2f", mVendorTransportRatesModel.getConveyanceFee()));
//                        tvTotalConveyanceFee.setText(calculateTotalConveyanceFee(mVendorTransportRatesModel.getConveyanceFee(), quantity));
                        tvNetTransporterPayment.setText(calculateNetTransporterPayment(totalFFBTransportCost, mVendorTransportRatesModel.getConveyanceFee()));
                    }
                } else {
                    transportRatesLayout.setVisibility(View.GONE);
                }
            }
        });

        quickPayCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (pref_date.getText().toString().matches("")) {
                        // Prevent checking the box
                        buttonView.setChecked(false);
                        showDialog(vendor_transport_Activity.this, "Please Select Preferred Date");
                    } else if (expquantatity.getText().toString().matches("")) {
                        // Prevent checking the box
                        buttonView.setChecked(false);
                        showDialog(vendor_transport_Activity.this, "Please Enter Excepted Quantity");
                    } else {
                        // Proceed normally
                        buttonView.setChecked(true);
                        showCustomDialog();
                    }
                } else {
                    showDialog(vendor_transport_Activity.this, "Please Accept the Terms and Conditions");
                }

                if (!(pref_date.getText().toString().matches("")) && !(expquantatity.getText().toString().matches("")) && quickPayCheckBox.isChecked()) {
                    setSubscribeBtnStyle(true);
                } else {
                    setSubscribeBtnStyle(false);
                }
//                if ((pref_date.getText().toString().matches("")) && (expquantatity.getText().toString().matches("")) && quickPayCheckBox.isChecked()) {
//                    Log.d("xxx", ((pref_date.getText().toString().matches("")) && (expquantatity.getText().toString().matches(""))) + " | " +  (!quickPayCheckBox.isChecked()));
//                    setSubscribeBtnStyle(true);
//                } else {
//                    setSubscribeBtnStyle(false);
//                }
            }
        });


//        try {
//            Date oneWayTripDate = input.parse(plantationdate);
//
//            plantation_date = output.format(oneWayTripDate);
//
//
//            Log.e("===============", "======currentData======" + output.format(oneWayTripDate));
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }

        Age.setText(dec.format(plot_Age) + " Ha (" + dec.format(plotarea) + " Acre)");
        area.setText(location);
        id_plot.setText(plot_id);
        landMark.setText(landmarkCode);
        cluster_name.setText(clustername);
        yop.setText(plantationdate);
        InterCrop.setText(interCrops);
        myCalendar = Calendar.getInstance();
        plantation_date = yop.getText().toString();
        int year = calendar.get(Calendar.YEAR);
        diff = year - Integer.valueOf(plantation_date);

        Log.e("diff===", diff + "");

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        //  edittext.setText(dateFormat.format(new Date()));


        try {
            Date oneWayTripDate = input.parse(dateFormat.format(new Date()));

            reformattedDate = output.format(oneWayTripDate);
            //  GetAll_tokens_closed();
            Log.e("===============", "======current===========" + reformattedDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        pref_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                datePickerDialog = DatePickerDialog.newInstance(vendor_transport_Activity.this, Year, Month, Day);
                datePickerDialog.setThemeDark(false);
                datePickerDialog.showYearPickerFirst(false);
                datePickerDialog.setTitle("Select Date");


                // Setting Min Date to today date
                // Setting Min Date to today date
                Calendar min_date_c = Calendar.getInstance();
//                min_date_c.set(Calendar.DATE, Day + 3);
                datePickerDialog.setMinDate(min_date_c);

                // Setting Max Date to next 2 years
                Calendar max_date_c = Calendar.getInstance();
                max_date_c.set(Calendar.YEAR, Year + 10);
                datePickerDialog.setMaxDate(max_date_c);


                //Disable all SUNDAYS and SATURDAYS between Min and Max Dates
                for (Calendar loopdate = min_date_c; min_date_c.before(max_date_c); min_date_c.add(Calendar.DATE, 1), loopdate = min_date_c) {
                    int dayOfWeek = loopdate.get(Calendar.DAY_OF_WEEK);
                    if (dayOfWeek == Calendar.SUNDAY) {
                        Calendar[] disabledDays = new Calendar[1];
                        disabledDays[0] = loopdate;
                        datePickerDialog.setDisabledDays(disabledDays);
                    }
                }


                datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {

                    @Override
                    public void onCancel(DialogInterface dialogInterface) {

                        //  Toast.makeText(LabourActivity.this, "Datepicker Canceled", Toast.LENGTH_SHORT).show();
                    }
                });

                datePickerDialog.show(getFragmentManager(), "DatePickerDialog");
            }
        });

        button_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if ((!(pref_date.getText().toString().matches("")) && !(expquantatity.getText().toString().matches("")) && quickPayCheckBox.isChecked())) {
                    if (quickPayCheckBox.isChecked()) {
                        if (isOnline())
                            AddvendortransportRequestHeader();
                        else {
                            showDialog(vendor_transport_Activity.this, getResources().getString(R.string.Internet));
                            //Toast.makeText(LoginActivity.this, "Please Check Internet Connection ", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        showDialog(vendor_transport_Activity.this, "Please Accept the Terms and Conditions");
                    }
                }
            }


        });

    }

    private void setSubscribeBtnStyle(boolean value) {
        if (value) {
            button_submit.setBackgroundResource(R.drawable.button_bg);

            button_submit.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));

        } else {
            button_submit.setBackgroundResource(R.drawable.custom_btn_style);

            button_submit.setTextColor(ContextCompat.getColor(this, R.color.text_dark_gray));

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
        content.setText(R.string.vendor_transport_terms_and_conditions);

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

    public static String calculateTransportCost(Double rate, Double expectedQuantity) {
        if (rate != null && expectedQuantity != null) {
            double result = rate * expectedQuantity;
            return String.format("%.2f", result);
        } else {
            return "0";
        }
    }

    public static String calculateFFBTransportCost(Double rate, Double requestRate, Double expectedQuantity) {
        if (rate != null && requestRate != null && expectedQuantity != null) {
            totalFFBTransportCost = (rate * expectedQuantity) + requestRate;
            return String.format("%.2f", totalFFBTransportCost);
        } else {
            return "0";
        }
    }

    public static String calculateTotalConveyanceFee(Double conveyanceFee, Double expectedQuantity) {
        if (conveyanceFee != null && expectedQuantity != null) {
            totalConveyanceFee = conveyanceFee * expectedQuantity;
            return String.format("%.2f", totalConveyanceFee);
        } else {
            return "0";
        }
    }


    public static String calculateNetTransporterPayment(double totalFFBTransportCost, Double conveyanceFee) {
        if (conveyanceFee != null) {
            double result = totalFFBTransportCost - conveyanceFee;
            return String.format("%.2f", result);
        } else {
            return "0";
        }
    }


    private void AddvendortransportRequestHeader() {
        mdilogue.show();
        JsonObject object = transReuestobject();
        Log.d("www", "Request Object: " + object.toString());
        ApiService service = ServiceFactory.createRetrofitService(this, ApiService.class);
        mSubscription = service.postvendorLatrans(object)
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Subscriber<LobourResponse>() {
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

                    @Override
                    public void onNext(LobourResponse lobourResponse) {
                        if (lobourResponse.getIsSuccess()) {
                            mdilogue.dismiss();
                            button_submit.setEnabled(false);
                            new Handler().postDelayed(new Runnable() {
                                @RequiresApi(api = Build.VERSION_CODES.M)
                                @Override
                                public void run() {

                                    String date = pref_date.getText().toString();
                                    List<MSGmodel> displayList = new ArrayList<>();


                                    displayList.add(new MSGmodel("Expected Quantity", expquantatity.getText() + ""));

                                    displayList.add(new MSGmodel(getResources().getString(R.string.slecteddate), date));


//
                                    //   Log.d(TAG, "------ analysis ------ >> get selected_name in String(): " );

                                    showSuccessDialog(displayList, getResources().getString(R.string.ffb_transport_success));
                                }
                            }, 300);
                        } else {
                            showDialog(vendor_transport_Activity.this, getResources().getString(R.string.failmsg));
                        }

                    }


                });
    }

    private JsonObject transReuestobject() {
        TransportvendorRequest requestModel = new TransportvendorRequest();

        requestModel.setFarmerCode(farmerCode);
        requestModel.setFarmerName(farmerName); // or SharedPrefsData.getusername(this)
        requestModel.setPlotCode(plot_id);
        requestModel.setPlotVillage(location);
        requestModel.setPalmArea(plot_Age);
        requestModel.setFarmerRequest(true);
        requestModel.setYearofPlanting(plantationdate);
        requestModel.setClusterId(clusterId);
        requestModel.setStateCode(statecode);
        requestModel.setStateName(statename);
        requestModel.setExpectedQuantity(expquantatity.getText().toString());
        requestModel.setPreferredDate(reformattedDate);
        requestModel.setActive(true);
        requestModel.setCreatedByUserId(User_id);
        requestModel.setCreatedDate(currentDate);     // Format as "yyyy-MM-dd"
        requestModel.setUpdatedByUserId(User_id);
        requestModel.setUpdatedDate(currentDate);     // Same format

        return new Gson().toJsonTree(requestModel).getAsJsonObject();
    }


    private boolean validations() {
        if (quickPayCheckBox.isChecked()) {
            if (expquantatity.getText().toString().matches("")) {
                // Toasty.error(LabourActivity.this, "Please Select the Date", Toast.LENGTH_SHORT).show();
                showDialog(vendor_transport_Activity.this, getResources().getString(R.string.enterquantity));
                return false;
            }
            if (pref_date.getText().toString().matches("")) {
                // Toasty.error(LabourActivity.this, "Please Select the Date", Toast.LENGTH_SHORT).show();
                showDialog(vendor_transport_Activity.this, getResources().getString(R.string.date_selectiomn));
                return false;
            }
        } else {
//                    Toast.makeText(this, "Please Accept the Terms and Conditions", Toast.LENGTH_SHORT).show();
            showDialog(vendor_transport_Activity.this, "Please Accept the Terms and Conditions");
        }
//        if (expquantatity.getText().toString().matches("")) {
//            // Toasty.error(LabourActivity.this, "Please Select the Date", Toast.LENGTH_SHORT).show();
//            showDialog(vendor_transport_Activity.this, getResources().getString(R.string.enterquantity));
//            return false;
//        }
//        if (pref_date.getText().toString().matches("")) {
//            // Toasty.error(LabourActivity.this, "Please Select the Date", Toast.LENGTH_SHORT).show();
//            showDialog(vendor_transport_Activity.this, getResources().getString(R.string.date_selectiomn));
//            return false;
//        }

        return true;
    }


    private void intview() {
        created_user = SharedPrefsData.getCreatedUser(vendor_transport_Activity.this);

        User_id = created_user.getResult().getUserInfos().getId();

        String middlename = created_user.getResult().getUserInfos().getMiddleName();
        String finalmiddlename = "";
        if ((middlename != null && !middlename.isEmpty() && !middlename.equals("null"))) {
            finalmiddlename = middlename + " ";
        }
        Farmer_name = created_user.getResult().getUserInfos().getFirstName() + " " + finalmiddlename + created_user.getResult().getUserInfos().getLastName();

        currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Log.i("LOG_RESPONSE date ", currentDate);
        Age = findViewById(R.id.age_plot);
        id_plot = findViewById(R.id.plot);
        InterCrop = findViewById(R.id.intercrop);
        area = findViewById(R.id.palmArea);
        yop = findViewById(R.id.yop);
        landMark = findViewById(R.id.landmark);
        expquantatity = findViewById(R.id.expquantatity);
        pref_date = findViewById(R.id.pref_date);
        cluster_name = findViewById(R.id.cluster_officer);
//        status_text=findViewById(R.id.status);
        home_btn = (ImageView) findViewById(R.id.home_btn);
        backImg = (ImageView) findViewById(R.id.back);
        multiSelectionSpinner = (MultiSelectionSpinner) findViewById(R.id.spinner_labour_type);
        terms = (TextView) findViewById(R.id.terms);
        labourSpinner = (Spinner) findViewById(R.id.labour_duration);
        // edittext = (EditText) findViewById(R.id.date_display);
        checkbox = (CheckBox) findViewById(R.id.checkBox);
        check_box = (CheckBox) findViewById(R.id.check_Box);
        button_submit = findViewById(R.id.req_vendortransport);

        transportRatesLayout = findViewById(R.id.transportRatesLayout);
        tvTransportFixedRate = (TextView) findViewById(R.id.tvTransportFixedRate);
        tvRate = (TextView) findViewById(R.id.tvRate);
        tvReceivedQty = (TextView) findViewById(R.id.tvReceivedQty);
        tvTotalTransportCost = (TextView) findViewById(R.id.tvTotalTransportCost);
        tvTotalFFBTransportCost = (TextView) findViewById(R.id.tvTotalFFBTransportCost);
//        tvConveyanceFee = (TextView) findViewById(R.id.tvConveyanceFee);
//        tvTotalConveyanceFee = (TextView) findViewById(R.id.tvTotalConveyanceFee);
        tvNetTransporterPayment = (TextView) findViewById(R.id.tvNetTransporterPayment);
        quickPayCheckBox = (CheckBox) findViewById(R.id.quickPayCheckBox);


        calendar = Calendar.getInstance();

        Year = calendar.get(Calendar.YEAR);
        Month = calendar.get(Calendar.MONTH);
        Day = calendar.get(Calendar.DAY_OF_MONTH);
        Hour = calendar.get(Calendar.HOUR_OF_DAY);
        Minute = calendar.get(Calendar.MINUTE);
        mdilogue = (SpotsDialog) new SpotsDialog.Builder()
                .setContext(this)
                .setTheme(R.style.Custom)
                .build();

        fetchTransportRatesByZoneId(zoneId);

        if ((pref_date.getText().toString().matches("")) && (expquantatity.getText().toString().matches(""))) {
            quickPayCheckBox.setChecked(false);
        } else {
            quickPayCheckBox.setChecked(true);
        }
        Log.d("xxx", ((pref_date.getText().toString().matches("")) && (expquantatity.getText().toString().matches(""))) + " | " + (!quickPayCheckBox.isChecked()));
        if (!(pref_date.getText().toString().matches("")) && !(expquantatity.getText().toString().matches("")) && quickPayCheckBox.isChecked()) {
            setSubscribeBtnStyle(true);
        } else {
            setSubscribeBtnStyle(false);
        }
    }

    @Override
    public void onDateSet(DatePickerDialog view, int year,
                          int monthOfYear, int dayOfMonth) {
        int month = monthOfYear + 1;
        String formattedMonth = "" + month;
        String formattedDayOfMonth = "" + dayOfMonth;

        if (month < 10) {

            formattedMonth = "0" + month;
        }
        if (dayOfMonth < 10) {

            formattedDayOfMonth = "0" + dayOfMonth;
        }
        String dateVal = formattedDayOfMonth + "/" + formattedMonth + "/" + year;


        pref_date.setText(dateVal);


        SimpleDateFormat input = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat output = new SimpleDateFormat("yyyy/MM/dd");
        try {
            Date oneWayTripDate = input.parse(dateVal);

            reformattedDate = output.format(oneWayTripDate);
            //  GetAll_tokens_closed();
            Log.e("===============", "======sending_date===========" + reformattedDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

    }

    private void fetchTransportRatesByZoneId(int zoneId) {
        mdilogue.show();
        Log.d("fetchTransportRatesByZoneId", APIConstantURL.getFFBTransportRatesByZoneId + zoneId);
        ApiService service = ServiceFactory.createRetrofitService(getApplicationContext(), ApiService.class);
        Subscription mSubscription = service.getTransportRatesByZoneId(APIConstantURL.getFFBTransportRatesByZoneId + zoneId)
                .subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Subscriber<Map<String, Object>>() {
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
//                        showDialog(mContext.getApplicationContext(), "Server Not Responding, Please Try Again");
                        Toast.makeText(getApplicationContext(), "Server Not Responding, Please Try Again", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onNext(Map<String, Object> response) {
                        mdilogue.dismiss();

                        // Initialize Gson
                        Gson gson = new Gson();

                        // Convert listResult to JSON and then to your model
                        Object listResultObj = response.get("listResult");
                        if (listResultObj instanceof List) {
                            List<?> listResult = (List<?>) listResultObj;
                            if (!listResult.isEmpty()) {
                                // Convert the first object in listResult to JSON
                                String json = gson.toJson(listResult.get(0));

                                // Deserialize to your model
                                mVendorTransportRatesModel = gson.fromJson(json, VendorTransportRatesModel.class);

                                // Use the model as needed
                                Log.d("VendorRate", "Rate: " + mVendorTransportRatesModel.getRate());
                            } else {
                                Toast.makeText(getApplicationContext(), "No transport rates found", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(getApplicationContext(), "Invalid response format", Toast.LENGTH_SHORT).show();
                        }
                    }

                });
    }
}
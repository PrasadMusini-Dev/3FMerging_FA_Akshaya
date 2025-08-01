package in.calibrage.AkshayaFA.Adapter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

import dmax.dialog.SpotsDialog;
import in.calibrage.AkshayaFA.Model.LabourRecommendationsModel;
import in.calibrage.AkshayaFA.R;
import in.calibrage.AkshayaFA.Views.Activities.FertilizerActivity;
import in.calibrage.AkshayaFA.Views.Activities.LabourActivity;
import in.calibrage.AkshayaFA.Views.Activities.vendor_transport_Activity;
import in.calibrage.AkshayaFA.common.AnimationUtil;
import in.calibrage.AkshayaFA.service.APIConstantURL;
import in.calibrage.AkshayaFA.service.ApiService;
import in.calibrage.AkshayaFA.service.ServiceFactory;
import retrofit2.adapter.rxjava.HttpException;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;


public class transport_plotadapter extends RecyclerView.Adapter<transport_plotadapter.ViewHolder>{

    List<LabourRecommendationsModel.ListResult> recomm_Set;
    public Context mContext;
    private SpotsDialog mdilogue;

    DecimalFormat dec = new DecimalFormat("####0.00");
    public transport_plotadapter(  List<LabourRecommendationsModel.ListResult> recomm_Set, Context context) {
        this.recomm_Set = recomm_Set;
        this.mContext=context;
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem= layoutInflater.inflate(R.layout.recommendation_list_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(listItem);


        mdilogue = (SpotsDialog) new SpotsDialog.Builder()
                .setContext(parent.getContext())
                .setTheme(R.style.Custom)
                .build();

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {


        holder.textViewplotId.setText(recomm_Set.get(position).getPlotcode());
        DecimalFormat df = new DecimalFormat("#,###,##0.00");

        holder.textViewpalmArea.setText(df.format(recomm_Set.get(position).getPalmArea())+" Ha ("+ dec.format(recomm_Set.get(position).getPalmAreainAcres() ) + " Acre)");
        holder.textViewLocation.setText(recomm_Set.get(position).getVillageName());
        holder.landmark.setText(recomm_Set.get(position).getLandMark() );
        holder.textViewstatus.setText(recomm_Set.get(position).getStatusType() );
        holder.farmer_Code.setText(recomm_Set.get(position).getFarmerCode());
        holder.plot_Mandal.setText(recomm_Set.get(position).getMandalName());
        holder.plot_State.setText(recomm_Set.get(position).getStateName());
        holder.plot_District.setText(recomm_Set.get(position).getDistrictName());
        holder.cluster_name.setText(recomm_Set.get(position).getClusterName());
        holder.yop.setText(recomm_Set.get(position).getDateOfPlanting() );
        Log.e("date",recomm_Set.get(position).getDateOfPlanting() );

        final double selected_plot =recomm_Set.get(position).getPalmArea() ;
        final double selected_palm =recomm_Set.get(position).getPalmAreainAcres() ;
        final String interCrops =recomm_Set.get(position).getInterCrops() ;
        holder.card_view.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                // check request here
//                String subUrl = "farmerCode/$plotCode/$requestTypeId";
                String subUrl = holder.farmer_Code.getText() + "/" + recomm_Set.get(position).getPlotcode() + "/" + 119;

                Intent intent = new Intent(mContext, vendor_transport_Activity.class);
                intent.putExtra("plotid",    holder.textViewplotId.getText());
                intent.putExtra("plotAge",    selected_plot);
                intent.putExtra("plotarea",    selected_palm);
                intent.putExtra("plotVillage",    holder.textViewLocation.getText());
                intent.putExtra("farmerCode",    holder.farmer_Code.getText());
                intent.putExtra("farmerName",    recomm_Set.get(position).getFarmerName());
                intent.putExtra("landMark",    holder.landmark.getText());
                intent.putExtra("status",    holder.textViewstatus.getText());
                intent.putExtra("plotMandal",    holder.plot_Mandal.getText());
                intent.putExtra("plotState",    holder.plot_State.getText());
                intent.putExtra("plotDistrict",    holder.plot_District.getText());
                intent.putExtra("cluster_name",    holder.cluster_name.getText());
                intent.putExtra("interCrop",   interCrops);
                intent.putExtra("cluster_Id",    recomm_Set.get(position).getClusterId());
                intent.putExtra("statusTypeId",   recomm_Set.get(position).getStatusTypeId());
                intent.putExtra("date_of_plandation",   recomm_Set.get(position).getDateOfPlanting());
                intent.putExtra("statename",   recomm_Set.get(position).getStateName());
                intent.putExtra("statecode",   recomm_Set.get(position).getStateCode());
                intent.putExtra("zoneId",   recomm_Set.get(position).getZoneId());


                Log.e("plotDistrict====", (String) holder.plot_Mandal.getText());
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                if(recomm_Set.get(position).getZoneId() != null) {
                    checkVendorTransportRequest(subUrl, intent);
                } else {
                    showDialog("Unable to raise request. Zone ID is not allocated to this plot.");
                }
            }
        });

        AnimationUtil.animate(holder, true);
    }
    @Override
    public int getItemCount() {
        return recomm_Set.size();
    }

    // '$baseUrl$canRaiseRequestVendorTransport$farmerCode/$plotCode/$requestTypeId'
//    String subUrl = "farmerCode/$plotCode/$requestTypeId";

    private void checkVendorTransportRequest(String subUrl, Intent intent) {
        mdilogue.show();
        Log.d("checkVendorTransportRequest", APIConstantURL.canRaiseRequestVendorTransport + subUrl);
        ApiService service = ServiceFactory.createRetrofitService(mContext, ApiService.class);
        Subscription mSubscription = service.checkTransportRequestApi(APIConstantURL.canRaiseRequestVendorTransport + subUrl)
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
//                        Toast.makeText(mContext, "Server Not Responding, Please Try Again", Toast.LENGTH_SHORT).show();
                        showDialog("Server Not Responding, Please Try Again");
                    }

                    @Override
                    public void onNext(Map<String, Object> response) {
                        mdilogue.dismiss();

                        Object isSuccessObj = response.get("isSuccess");

                        if (isSuccessObj instanceof Boolean && (Boolean) isSuccessObj) {
                            // isSuccess is true
                            // Navigate to the next activity
                            mContext.startActivity(intent);
                        } else{
                            String endUserMessage = (String) response.get("endUserMessage");
                            showDialog(endUserMessage);
                        }
                    }
                });
    }


    public void showDialog(String msg) {
        final Dialog dialog = new Dialog(mContext, R.style.DialogSlideAnim);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.dialog);
        final ImageView img = dialog.findViewById(R.id.img_cross);

        TextView text = (TextView) dialog.findViewById(R.id.text_dialog);
        text.setText(msg);
        Button dialogButton = (Button) dialog.findViewById(R.id.btn_dialog);
        dialogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                ((Animatable) img.getDrawable()).start();
            }
        }, 500);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textViewplotId;
        public TextView textViewpalmArea;
        public TextView textViewLocation;
        public TextView textViewstatus,date_plantation,landmark,yop,cluster_name;
        public CardView card_view;
        public TextView farmer_Code,plot_Mandal,plot_State,plot_District;
        public ViewHolder(View itemView) {
            super(itemView);
            this.textViewplotId = (TextView) itemView.findViewById(R.id.plotId);
            this.textViewpalmArea = (TextView) itemView.findViewById(R.id.palmArea);
            this.textViewLocation = (TextView) itemView.findViewById(R.id.location);
            this.textViewstatus = (TextView) itemView.findViewById(R.id.status);
            this.farmer_Code = (TextView) itemView.findViewById(R.id.farmer_Code);
            this.plot_Mandal = (TextView) itemView.findViewById(R.id.plot_Mandal);
            this.plot_State = (TextView) itemView.findViewById(R.id.plot_State);
            this.plot_District = (TextView) itemView.findViewById(R.id.plot_District);
            this.date_plantation = (TextView) itemView.findViewById(R.id.date_plantation);
            this.landmark = (TextView) itemView.findViewById(R.id.landmark);
            this.yop = (TextView) itemView.findViewById(R.id.yop);
            this.card_view =  (CardView) itemView.findViewById(R.id.card_view);
            this.cluster_name=(TextView)itemView.findViewById(R.id.status);
        }


    }
}
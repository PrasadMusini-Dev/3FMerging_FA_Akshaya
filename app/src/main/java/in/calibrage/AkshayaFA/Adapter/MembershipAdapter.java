package in.calibrage.AkshayaFA.Adapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import in.calibrage.AkshayaFA.Model.MembershipPlan;
import in.calibrage.AkshayaFA.R;

public class MembershipAdapter extends RecyclerView.Adapter<MembershipAdapter.ViewHolder> {

    private List<MembershipPlan> planList;
    private int selectedPosition = -1;

    public interface OnPlanSelectedListener {
        void onSelected(MembershipPlan plan);
    }

    private final OnPlanSelectedListener listener;

    public MembershipAdapter(List<MembershipPlan> planList, OnPlanSelectedListener listener) {
        this.planList = planList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MembershipAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_membership_plan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MembershipPlan plan = planList.get(position);
        holder.planName.setText(plan.getPlanName());
        holder.planDetails.setText(plan.getValidityDays() > 0 ? plan.getValidityDays() + " Days" : "₹" + plan.getCostPerMetricTon() + "/MT");

        // Highlight selected item
        holder.cardView.setBackgroundColor(selectedPosition == position ? 0xFFE0F7FA : 0xFFFFFFFF);

        holder.itemView.setOnClickListener(v -> {
            selectedPosition = position;
            notifyDataSetChanged();
            listener.onSelected(plan);
        });
    }

    @Override
    public int getItemCount() {
        return planList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView planName, planDetails;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            planName = itemView.findViewById(R.id.planName);
            planDetails = itemView.findViewById(R.id.planDetails);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }
}

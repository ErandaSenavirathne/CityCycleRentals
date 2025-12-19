package com.example.citycyclerentals;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BikeAdapter extends RecyclerView.Adapter<BikeAdapter.BikeViewHolder> {

    private Context context;
    private List<Bike> bikeList;

    public BikeAdapter(Context context, List<Bike> bikeList) {
        this.context = context;
        this.bikeList = bikeList;
    }

    @Override
    public BikeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_bike, parent, false);
        return new BikeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(BikeViewHolder holder, int position) {
        Bike bike = bikeList.get(position);
        holder.tvBikeName.setText(bike.getName());
        holder.tvBikeType.setText(bike.getType());
        holder.tvBikePrice.setText(String.valueOf(bike.getPrice()));
        holder.tvBikeModel.setText(bike.getModel());
    }

    @Override
    public int getItemCount() {
        return bikeList.size();
    }

    // ViewHolder to hold the bike item views
    public static class BikeViewHolder extends RecyclerView.ViewHolder {
        TextView tvBikeName, tvBikeType, tvBikePrice, tvBikeModel;

        public BikeViewHolder(View itemView) {
            super(itemView);
            tvBikeName = itemView.findViewById(R.id.tvBikeName);
            tvBikeType = itemView.findViewById(R.id.tvBikeType);
            tvBikePrice = itemView.findViewById(R.id.tvBikePrice);
            tvBikeModel = itemView.findViewById(R.id.tvBikeModel);
        }
    }
}

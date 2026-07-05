package com.example.ceylotrip;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class PackageAdapter extends RecyclerView.Adapter<PackageAdapter.ViewHolder> {
    Context context;
    List<PackageModel> packageList;

    public PackageAdapter(Context context, List<PackageModel> packageList) {
        this.context = context;
        this.packageList = packageList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_package, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PackageModel model = packageList.get(position);

        holder.tvTitle.setText(model.getTitle());
        holder.tvDuration.setText(model.getDuration());
        holder.tvPrice.setText("Rs. " + model.getPrice());

        Glide.with(context)
                .load(model.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivPackageImage);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailsActivity.class);
            intent.putExtra("title", model.getTitle());
            intent.putExtra("duration", model.getDuration());
            intent.putExtra("price", model.getPrice());
            intent.putExtra("imageUrl", model.getImageUrl());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return packageList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDuration, tvPrice;
        ImageView ivPackageImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvPackageTitle);
            tvDuration = itemView.findViewById(R.id.tvPackageDuration);
            tvPrice = itemView.findViewById(R.id.tvPackagePrice);
            ivPackageImage = itemView.findViewById(R.id.ivPackageImage);
        }
    }
}
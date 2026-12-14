package com.example.finalexamapp;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> items;
    private String activeDate;

    public ProductAdapter(List<Product> items, String activeDate) {
        this.items = items;
        this.activeDate = activeDate;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProduct;
        TextView tvName, tvType, tvQty, tvNormalPrice, tvDiscountPrice, tvDiscountInfo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProduct = itemView.findViewById(R.id.ivProduct);
            tvName = itemView.findViewById(R.id.tvName);
            tvType = itemView.findViewById(R.id.tvProductType);
            tvQty = itemView.findViewById(R.id.tvQty);
            tvNormalPrice = itemView.findViewById(R.id.tvNormalPrice);
            tvDiscountPrice = itemView.findViewById(R.id.tvDiscountPrice);
            tvDiscountInfo = itemView.findViewById(R.id.tvDiscountInfo);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = items.get(position);
        int resId = p.imageResId != 0 ? p.imageResId : R.drawable.ic_launcher_foreground;
        holder.ivProduct.setImageResource(resId);
        holder.tvName.setText(p.name);
        holder.tvType.setText(p.productType != null && !p.productType.trim().isEmpty()
                ? "Type: " + p.productType : "Type: General");
        holder.tvQty.setText("Qty: " + p.quantity);

        boolean dateOk = p.discountDate == null || p.discountDate.trim().isEmpty()
                || p.discountDate.trim().equals(activeDate.trim());
        boolean discountActive = p.discountPercent > 0 && p.discountPercent <= 100 && dateOk;

        String normalStr = String.format(Locale.getDefault(), "%.2f", p.normalPrice);

        if (discountActive) {
            double finalPrice = p.normalPrice * (100 - p.discountPercent) / 100.0;
            String discStr = String.format(Locale.getDefault(), "%.2f", finalPrice);

            holder.tvNormalPrice.setText("Normal: " + normalStr);
            holder.tvNormalPrice.paintFlags(holder.tvNormalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

            holder.tvDiscountPrice.setVisibility(View.VISIBLE);
            holder.tvDiscountPrice.setText("Discount: " + discStr + " (" + p.discountPercent + "% off)");

            holder.tvDiscountInfo.setVisibility(View.VISIBLE);
            holder.tvDiscountInfo.setText(p.discountDate != null && !p.discountDate.trim().isEmpty()
                    ? "Promo date: " + p.discountDate : "Discount active");
        } else {
            holder.tvNormalPrice.setText("Price: " + normalStr);
            holder.tvNormalPrice.setPaintFlags(holder.tvNormalPrice.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            holder.tvDiscountPrice.setVisibility(View.GONE);
            holder.tvDiscountInfo.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public void updateData(List<Product> newItems, String newDate) {
        this.items = newItems;
        this.activeDate = newDate;
        notifyDataSetChanged();
    }
}

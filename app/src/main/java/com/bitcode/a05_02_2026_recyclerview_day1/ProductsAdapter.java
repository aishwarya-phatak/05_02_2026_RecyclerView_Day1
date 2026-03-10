package com.bitcode.a05_02_2026_recyclerview_day1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductsAdapter extends RecyclerView.Adapter<ProductsAdapter.ProductViewHolder> {

    ArrayList<Product> products;
    public ProductsAdapter(ArrayList<Product> productArrayList){
        this.products = productArrayList;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder{
        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            TextView txtProductName = (TextView) itemView;
        }
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View productTxtView = new TextView(parent.getContext());
        return new ProductViewHolder(productTxtView);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        TextView txtView = (TextView) holder.itemView;
        txtView.setText(products.get(position).productName + "      " + products.get(position).productPrice);
    }

    @Override
    public int getItemCount() {
        return this.products.size();
    }
}

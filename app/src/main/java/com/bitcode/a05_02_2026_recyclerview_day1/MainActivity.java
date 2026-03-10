package com.bitcode.a05_02_2026_recyclerview_day1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerViewForProducts;
    ProductsAdapter productsAdapter;
    LinearLayoutManager linearLayoutManager;
    ArrayList<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initArrayList();
        initViews();
    }

    public void initViews(){
            recyclerViewForProducts = findViewById(R.id.recyclerViewForProducts);
            productsAdapter = new ProductsAdapter(products);
            recyclerViewForProducts.setAdapter(productsAdapter);

            linearLayoutManager = new LinearLayoutManager(this,
                    LinearLayoutManager.VERTICAL,
                    false);
            recyclerViewForProducts.setLayoutManager(linearLayoutManager);
    }

    public void initArrayList(){
        products = new ArrayList<Product>();
        for(int i = 0;i<20;i++) {
            products.add(new Product(i+ 100,
                    "Product" + i,
                    i * 1000 + 522
                    )
            );
        }
    }
}
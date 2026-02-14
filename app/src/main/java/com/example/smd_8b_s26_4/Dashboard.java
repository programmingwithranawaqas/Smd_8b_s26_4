package com.example.smd_8b_s26_4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import java.util.ArrayList;

public class Dashboard extends AppCompatActivity implements OrderNumFragment.OnOrderItemClicked {

    View vIsPortrait;

    TextView tvOrderDetail;
    FragmentManager manager;
    OrderDetailFragment orderDetailFragment;
    OrderNumFragment orderNumFragment;
    View orderDetailView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        manager = getSupportFragmentManager();
        orderDetailFragment = (OrderDetailFragment) manager.findFragmentById(R.id.orderDetailFragment);
        orderNumFragment = (OrderNumFragment) manager.findFragmentById(R.id.orderNumberFragment);
        orderDetailView = orderDetailFragment.requireView();
        vIsPortrait = findViewById(R.id.vIsPortrait);
        tvOrderDetail = orderDetailView.findViewById(R.id.tvOrderDetail);
        onOrderItemClick(MyApplication.orders.get(0));

        manager.popBackStack();

        if(vIsPortrait == null)
        {
            manager.beginTransaction()
                    .show(orderNumFragment)
                    .show(orderDetailFragment)
                    .commit();
        }
        else
        {
            manager.beginTransaction()
                    .show(orderNumFragment)
                    .hide(orderDetailFragment)
                    .commit();
        }

    }

    @Override
    public void onOrderItemClick(Order order) {
        tvOrderDetail.setText(order.getOrderDetail());

        if(vIsPortrait!=null)
        {
            manager.beginTransaction()
                    .hide(orderNumFragment)
                    .show(orderDetailFragment)
                    .addToBackStack(null)
                    .commit();
        }

    }

    //    public void onOrderClick(Order order)
//    {
//        tvOrderDetail.setText(order.getOrderDetail());
//    }
}
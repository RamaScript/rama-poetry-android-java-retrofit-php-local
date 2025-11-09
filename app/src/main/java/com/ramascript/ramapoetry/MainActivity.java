package com.ramascript.ramapoetry;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ramascript.ramapoetry.Adapter.PoetryAdapter;
import com.ramascript.ramapoetry.Api.ApiClient;
import com.ramascript.ramapoetry.Api.ApiInterface;
import com.ramascript.ramapoetry.Models.PoetryModel;
import com.ramascript.ramapoetry.Response.GetPoetryResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    PoetryAdapter poetryAdapter;
    List<PoetryModel> poetryModelList = new ArrayList<>();
    ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    //    poetryModelList.add(new PoetryModel(1, "New Shayri", "Rama", "2-apr-24"));

        initialization();
        setadapter(poetryModelList);
        getdata();
    }

    private void initialization(){
        recyclerView = findViewById(R.id.poetry_recyclerview);
        Retrofit retrofit = ApiClient.getclient() ;
        apiInterface = retrofit.create(ApiInterface.class);
    }

    private void setadapter(List<PoetryModel> poetryModels){
        poetryAdapter = new PoetryAdapter(this,poetryModels);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(poetryAdapter);

    }

    private void getdata(){
        apiInterface.getpoetry().enqueue(new Callback<GetPoetryResponse>() {
            @Override
            public void onResponse(Call<GetPoetryResponse> call, Response<GetPoetryResponse> response) {
                try {
                    if (response != null) {
                        if (response.body().getStatus().equals("1")) {
                            setadapter(response.body().getData());
                        } else {
                            Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }
                catch (Exception e){
                    Log.e("failure ", e.getLocalizedMessage());
                }
            }
            @Override
            public void onFailure(Call<GetPoetryResponse> call, Throwable throwable) {
                Log.e("failure ", throwable.getLocalizedMessage());
            }
        });
    }
}
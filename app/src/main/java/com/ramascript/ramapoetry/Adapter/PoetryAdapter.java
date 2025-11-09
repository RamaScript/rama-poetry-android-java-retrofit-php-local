package com.ramascript.ramapoetry.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.ramascript.ramapoetry.Models.PoetryModel;
import com.ramascript.ramapoetry.R;

import java.util.List;

public class PoetryAdapter extends RecyclerView.Adapter<PoetryAdapter.ViewHolder>{

    Context context;
    List<PoetryModel> poetryModels;

    public PoetryAdapter(Context context, List<PoetryModel> poetryModels) {
        this.context = context;
        this.poetryModels = poetryModels;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.poetry_list_design, parent, false);
        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.poetName.setText(poetryModels.get(position).getPoet_name());
        holder.poetry.setText(poetryModels.get(position).getPoetry_data());
        holder.date_time.setText(poetryModels.get(position).getDate_time());
    }

    @Override
    public int getItemCount() {
        return poetryModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{


        TextView poetName,poetry,date_time;
        AppCompatButton update,delete;

        public ViewHolder(@NonNull View itemView) {

            super(itemView);

            poetName = itemView.findViewById(R.id.textview_poetName);
            poetry = itemView.findViewById(R.id.textview_poetryData);
            date_time = itemView.findViewById(R.id.textview_poetryDateandtime);
            update = itemView.findViewById(R.id.update_btn);
            delete = itemView.findViewById(R.id.delete_btn);
        }
    }
}

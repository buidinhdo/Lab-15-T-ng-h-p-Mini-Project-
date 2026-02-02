package com.example.lab15_tnghpminiproject.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab15_tnghpminiproject.DetailActivity;
import com.example.lab15_tnghpminiproject.R;
import com.example.lab15_tnghpminiproject.model.News;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {

    Context context;
    List<News> list;

    public NewsAdapter(Context c, List<News> l) {
        context = c;
        list = l;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup p, int v) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_news, p, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int i) {
        News n = list.get(i);

        h.title.setText(n.title);
        h.body.setText(n.body);

        Glide.with(context)
                .load(n.imageUrl)
                .centerCrop()
                .placeholder(R.drawable.news)
                .into(h.img);

        h.itemView.setOnClickListener(v -> {
            Intent it = new Intent(context, DetailActivity.class);
            it.putExtra("title", n.title);
            it.putExtra("body", n.body);
            it.putExtra("image", n.imageUrl);
            context.startActivity(it);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, body;
        ImageView img;

        ViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.txtTitle);
            body = v.findViewById(R.id.txtDesc);
            img = v.findViewById(R.id.imgNews);
        }
    }
}

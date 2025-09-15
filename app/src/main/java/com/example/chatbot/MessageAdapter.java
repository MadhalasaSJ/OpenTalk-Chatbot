package com.example.chatbot;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.viewHolder>{

    List<MessageModel>modelList;

    Context context;



    public MessageAdapter(List<MessageModel> list) {
        this.modelList=modelList;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_message,parent,false);
        viewHolder Holder= new viewHolder(view);
        return Holder;

    }


    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {

        MessageModel message = modelList.get(position);

        if (message.getSentBy().equals(MessageModel.SENT_BY_BOT)){


            holder.leftview.setVisibility(View.GONE);
            holder.rightview.setVisibility(View.VISIBLE);
            holder.right_text.setText(message.getMessage());
        }
        else {
            holder.rightview.setVisibility(View.GONE);
            holder.leftview.setVisibility(View.VISIBLE);
            holder.left_text.setText(message.getMessage());

        }

    }

    @Override
    public int getItemCount() {
        if(modelList==null) return 0;
        return modelList.size();
    }


    public class viewHolder extends RecyclerView.ViewHolder{

        LinearLayout leftview,rightview;
        TextView left_text,right_text;

        public viewHolder(@NonNull View itemView) {
            super(itemView);

            leftview= itemView.findViewById(R.id.leftview);
            rightview=itemView.findViewById(R.id.rightview);
            left_text=itemView.findViewById(R.id.left_message);
            right_text=itemView.findViewById(R.id.right_message);
        }


    }

    private class FirestoreRecyclerAdapter {
    }
}

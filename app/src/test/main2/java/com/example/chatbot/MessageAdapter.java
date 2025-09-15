package com.example.chatbot;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.viewHolder>{

    List<MessageModel>modelList;

    public MessageAdapter(List<MessageModel> list) {
        this.modelList=modelList;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message,null);
        viewHolder Holder= new viewHolder(view);
        return Holder;

    }

    @Override
    public void onBindViewHolder(@NonNull MessageAdapter.viewHolder holder, int position) {

        MessageModel model = modelList.get(position);

        if (model.getSentBy().equals(MessageModel.SENT_BY_ME)){


            holder.leftChat.setVisibility(View.GONE);
            holder.right_Chat.setVisibility(View.VISIBLE);
            holder.right_text.setText(model.getMessage());
        }
        else {
            holder.right_Chat.setVisibility(View.GONE);
            holder.leftChat.setVisibility(View.VISIBLE);
            holder.left_text.setText(model.getMessage());

        }

    }

    @Override
    public int getItemCount() {
        if(modelList==null) return 0;
        return modelList.size();
    }


    public class viewHolder extends RecyclerView.ViewHolder{

        ConstraintLayout leftChat,right_Chat;
        TextView left_text,right_text;

        public viewHolder(@NonNull View itemView) {
            super(itemView);

            leftChat= itemView.findViewById(R.id.leftchat);
            right_Chat=itemView.findViewById(R.id.right_chat);
            left_text=itemView.findViewById(R.id.left_message);
            right_text=itemView.findViewById(R.id.right_message);
        }


    }
}

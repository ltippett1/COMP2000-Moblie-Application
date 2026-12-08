package com.example.comp2000_moblieapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000_moblieapplication.R;
import com.example.comp2000_moblieapplication.models.Room;

import java.util.List;
public class RoomAdapter
    extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private List<Room> roomList;

    //Make book room buttons work
    private OnBookClickListener listener;

    public interface OnBookClickListener {
        void onBookClick (Room room);
    }

    public RoomAdapter(List<Room> roomList, OnBookClickListener listener) {

        this.roomList = roomList;
        this.listener = listener;
    }

    public static class RoomViewHolder
        extends RecyclerView.ViewHolder {

        TextView txtRoomName;
        TextView txtRoomType;
        TextView txtCapacity;
        TextView txtAvailability;

        Button btnBookRoom;

        public RoomViewHolder(
                @NonNull View itemView) {
            super(itemView);

            txtRoomName =
                    itemView.findViewById(
                            R.id.txtRoomName
                    );

            txtRoomType =
                    itemView.findViewById(
                            R.id.txtRoomType
                    );

            txtCapacity =
                    itemView.findViewById(
                            R.id.txtCapacity
                    );

            txtAvailability =
                    itemView.findViewById(
                            R.id.txtAvailability
                    );

            btnBookRoom =
                    itemView.findViewById(
                            R.id.btnBookRoom
                    );
        }
    }
    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(
                        parent.getContext())
                        .inflate(
                                R.layout.room_card,
                                parent,
                                false
                        );
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RoomViewHolder holder,
            int position) {

        Room room =
                roomList.get(position);

        holder.txtRoomName.setText(
                room.getRoomName()
        );

        holder.txtRoomType.setText(
                "Type: " +
                        room.getRoomType()
        );

        holder.txtCapacity.setText(
                "Capacity: " +
                        room.getCapacity()
        );

        holder.txtAvailability.setText(
                "Available: Yes"
        );

        holder.btnBookRoom.setOnClickListener(v -> {
            listener.onBookClick(room);
        });
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }
}

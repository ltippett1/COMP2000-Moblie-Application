package com.example.comp2000_moblieapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000_moblieapplication.R;
import com.example.comp2000_moblieapplication.models.Booking;
import com.example.comp2000_moblieapplication.models.Room;

import java.util.List;

public class AvailabilityAdapter
    extends RecyclerView.Adapter<AvailabilityAdapter.ViewHolder> {

    private List<Room> roomList;
    private List<Booking> bookingList;

    public AvailabilityAdapter(
            List<Room> roomList,
            List<Booking> bookingList) {

        this.roomList = roomList;
        this.bookingList = bookingList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtRoomName;
        TextView txtRoomStatus;
        TextView txtRoomTime;
        TextView txtRoomCapacity;

        public ViewHolder(
                @NonNull View itemView) {

            super(itemView);

            txtRoomName =
                    itemView.findViewById(
                            R.id.txtRoomName
                    );

            txtRoomStatus =
                    itemView.findViewById(
                            R.id.txtRoomStatus
                    );

            txtRoomTime =
                    itemView.findViewById(
                            R.id.txtRoomTime
                    );

            txtRoomCapacity =
                    itemView.findViewById(
                            R.id.txtRoomCapacity
                    );
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.vacant_room_card,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Room room =
                roomList.get(position);

        holder.txtRoomName.setText(
                room.getRoomName()
        );

        holder.txtRoomCapacity.setText(
                "Capacity: "
                + room.getCapacity()
        );

        holder.txtRoomStatus.setText(
                "Available"
        );

        holder.txtRoomTime.setText(
                "No booking"
        );

        for (Booking booking : bookingList) {

            if (booking.getRoomId()
                    == room.getRoomId()
            ) {
                holder.txtRoomStatus.setText(
                        "Booked"
                );

                holder.txtRoomTime.setText(
                        booking.getDate()
                        + " "
                        + booking.getStartTime()
                        + " - "
                        +booking.getEndTime()
                );

                break;
            }
        }
    }

    @Override
    public int getItemCount() {

        return roomList.size();
    }


}

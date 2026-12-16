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

import android.util.Log;

public class AvailabilityAdapter
    extends RecyclerView.Adapter<AvailabilityAdapter.ViewHolder> {

    private List<Room> roomList;
    private List<Booking> bookingList;
    //Select date and time
    private String selectedDate;
    private  String selectedStartTime;
    private String selectedEndTime;

    public AvailabilityAdapter(
            List<Room> roomList,
            List<Booking> bookingList,
            String selectedDate,
            String selectedStartTime,
            String selectedEndTime) {

        this.roomList = roomList;
        this.bookingList = bookingList;
        this.selectedDate = selectedDate;
        this.selectedStartTime = selectedStartTime;
        this.selectedEndTime = selectedEndTime;
    }

        //Update selected date and time period
        public void updateSelectedPeriod(String date, String startTime, String endTime) {

            this.selectedDate = date;
            this.selectedStartTime = startTime;
            this.selectedEndTime = endTime;

            Log.d(
                    "AVAILABILITY_TEST",
                    "Date: " + selectedDate +
                            " Start: " + selectedStartTime +
                            " End: " + selectedEndTime
            );

            //Refresh room cards
            notifyDataSetChanged();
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

        //Get current rooms
        Room room = roomList.get(position);

        holder.txtRoomName.setText(
                room.getRoomName()
        );

        holder.txtRoomStatus.setText("Available");
        holder.txtRoomCapacity.setText("Capacity: " + room.getCapacity());
        holder.txtRoomTime.setText("No matching bookings");

        //Check for time range error
        if (selectedStartTime != null &&
                selectedEndTime != null &&
                selectedStartTime.compareTo(selectedEndTime) >= 0) {

            holder.txtRoomStatus.setText("Invalid Time");
            holder.txtRoomTime.setText("The end time should be after the start time");

            return;
        }

        //This will check all bookings
        for (Booking booking : bookingList) {

            boolean sameRoom =
                    booking.getRoomId() == room.getRoomId();

            boolean matchesDate =
                    selectedDate == null || selectedDate.equals(booking.getDate());

            boolean approved =
                    "Approved".equalsIgnoreCase(booking.getStatus());

            //No time filter
            boolean matchesTime = true;

            if (selectedStartTime != null && selectedEndTime != null) {

                //Check for time overlap
                matchesTime =
                        selectedStartTime.compareTo(
                                booking.getEndTime()
                        ) < 0
                                && selectedEndTime.compareTo(
                                booking.getStartTime()
                        ) > 0;

            } else if (selectedStartTime != null) {

                matchesTime =
                        selectedStartTime.compareTo(
                                booking.getStartTime()
                        ) >= 0
                                && selectedEndTime.compareTo(
                                booking.getEndTime()
                        ) < 0;
            } else if (selectedEndTime != null) {

                matchesTime =
                        selectedEndTime.compareTo(
                                booking.getStartTime()
                        ) >= 0
                                && selectedEndTime.compareTo(
                                booking.getEndTime()
                        ) < 0;
            }

            //Display matching approved booking
            if (sameRoom && matchesDate && approved && matchesTime) {

                holder.txtRoomStatus.setText("Booked");

                holder.txtRoomTime.setText(
                        booking.getDate() + " " + booking.getStartTime() + " - " + booking.getEndTime()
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

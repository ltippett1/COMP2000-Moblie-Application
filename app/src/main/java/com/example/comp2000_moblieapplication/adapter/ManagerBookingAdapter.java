package com.example.comp2000_moblieapplication.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000_moblieapplication.R;
import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.models.Booking;

import java.util.List;
public class ManagerBookingAdapter
    extends RecyclerView.Adapter<ManagerBookingAdapter.ViewHolder> {

    private List<Booking> bookingList;
    private Context context;

    public ManagerBookingAdapter(
            List<Booking> bookingList,
            Context context) {

        this.bookingList = bookingList;
        this.context = context;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtEmployeeName;
        TextView txtBookingTime;
        TextView txtBookingReason;
        TextView txtBookingStatus;

        Button btnApprove;
        Button btnReject;

        public ViewHolder(
                @NonNull View itemView) {

            super (itemView);

            txtEmployeeName =
                    itemView.findViewById(
                            R.id.txtEmployeeName
                    );

            txtBookingTime =
                    itemView.findViewById(
                            R.id.txtBookingTime
                    );

            txtBookingReason =
                    itemView.findViewById(
                            R.id.txtBookingReason
                    );

            txtBookingStatus =
                    itemView.findViewById(
                            R.id.txtBookingStatus
                    );

            btnApprove =
                    itemView.findViewById(
                            R.id.btnApprove
                    );

            btnReject =
                    itemView.findViewById(
                            R.id.btnReject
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

                        R.layout.manager_employee_booking_card,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Booking booking =
                bookingList.get(position);

        holder.txtEmployeeName.setText(
                "User ID: "
                + booking.getUserId()
        );

        holder.txtBookingTime.setText(
                booking.getStartTime()
                + " - "
                +booking.getEndTime()
        );

        holder.txtBookingReason.setText(
                booking.getReason()
        );

        holder.txtBookingStatus.setText(
                booking.getStatus()
        );

        holder.btnApprove.setOnClickListener(v -> {

            BookingDao bookingDao =
                    new BookingDao(context);

            //Change booking status
            bookingDao.updateBookingStatus(
                    booking.getBookingId(),
                    "Approved"
            );

            booking.setStatus(
                    "Approved"
            );

            removeBooking(booking);
        });

        holder.btnReject.setOnClickListener(v -> {

            BookingDao bookingDao =
                    new BookingDao(context);

            //Change booking status
            bookingDao.updateBookingStatus(
                    booking.getBookingId(),
                    "Rejected"
            );

            booking.setStatus(
                    "Rejected"
            );

            removeBooking(booking);
        });
    }

    //Remove a processed booking from the waiting list
    private void removeBooking(Booking booking) {

        int position = bookingList.indexOf(booking);

        if (position != -1) {

            bookingList.remove(position);

            notifyItemRemoved(position);
        }
    }

    @Override
    public int getItemCount() {

        return bookingList.size();
    }
}

package com.example.comp2000_moblieapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000_moblieapplication.R;
import com.example.comp2000_moblieapplication.models.Booking;

import java.util.List;
public class BookingAdapter
    extends
        RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<Booking> bookingList;

        public BookingAdapter(List<Booking> bookingList) {

            this.bookingList = bookingList;
        }

        public static class BookingViewHolder
            extends RecyclerView.ViewHolder {

            TextView txtBookingRoomId;
            TextView txtBookingDate;
            TextView txtBookingTime;
            TextView txtBookingReason;
            TextView txtBookingStatus;

            public BookingViewHolder(
                    @NonNull View itemView) {

                super(itemView);

                txtBookingRoomId =
                        itemView.findViewById(
                                R.id.txtBookingRoomId
                        );

                txtBookingDate =
                        itemView.findViewById(
                                R.id.txtBookingDate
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

            }
        }

        @NonNull
                @Override
        public BookingViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent,
                int viewType) {

            View view =
                    LayoutInflater.from(
                            parent.getContext()
                    ).inflate(
                            R.layout.booked_room_card,
                            parent,
                            false
                    );

            return new BookingViewHolder(view);
        }

        @Override
                public void onBindViewHolder(
                        @NonNull BookingViewHolder holder, int position) {

            Booking booking =
                    bookingList.get(position);

            holder.txtBookingRoomId.setText(
                    "Room Id: "
                    + booking.getRoomId()
            );

            holder.txtBookingDate.setText(
                    booking.getDate()
            );

            holder.txtBookingTime.setText(
                    booking.getStartTime()
                    + " - "
                    + booking.getEndTime()
            );

            holder.txtBookingReason.setText(
                    booking.getReason()
            );

            holder.txtBookingStatus.setText(
                    booking.getStatus()
            );
        }

        @Override
                public int getItemCount() {

            return bookingList.size();
        }
    }


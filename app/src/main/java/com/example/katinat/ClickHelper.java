package com.example.katinat;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.google.android.material.snackbar.Snackbar;

public class ClickHelper {
    private static final String PREFS_NAME = "KatinatFavorites";

    public static void setupFavoriteView(Context context, View rootView, TextView textView,
                                         ImageView imageView, String shopId, String shopName) {
        boolean isFavorite = isFavorite(context, shopId);
        updateFavoriteView(context, textView, imageView, isFavorite);

        textView.setOnClickListener(view -> {
            boolean newStatus = !isFavorite(context, shopId);
            setFavorite(context, shopId, newStatus);
            updateFavoriteView(context, textView, imageView, newStatus);
            showFavoriteSnackbar(context, rootView, shopName, newStatus);
        });
    }

    private static void updateFavoriteView(Context context, TextView textView,
                                           ImageView imageView, boolean isFavorite) {
        if (isFavorite) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.yellow));
            textView.setText("Đã thêm vào danh sách quán yêu thích");

            if (imageView != null) {
                imageView.setImageResource(R.drawable.heart1);
            }
        } else {
            textView.setTextColor(ContextCompat.getColor(context, R.color.xanh));
            textView.setText("Thêm vào danh sách quán yêu thích");

            if (imageView != null) {
                imageView.setImageResource(R.drawable.heart);
            }
        }
    }

    private static void showFavoriteSnackbar(Context context, View rootView,
                                             String shopName, boolean isAdded) {
        String message = isAdded ?
                "Đã thêm " + shopName + " vào danh sách yêu thích" :
                "Đã xóa " + shopName + " khỏi danh sách yêu thích";

        Snackbar snackbar = Snackbar.make(rootView, message, Snackbar.LENGTH_SHORT);

        View snackbarView = snackbar.getView();
        snackbar.setBackgroundTint(ContextCompat.getColor(context, R.color.white));


        TextView textView = snackbarView.findViewById(com.google.android.material.R.id.snackbar_text);
        textView.setTextColor(ContextCompat.getColor(context, R.color.xanh));

        snackbar.show();
    }

    public static boolean isFavorite(Context context, String shopId) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(shopId, false);
    }

    public static void setFavorite(Context context, String shopId, boolean isFavorite) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(shopId, isFavorite);
        editor.apply();
    }
}
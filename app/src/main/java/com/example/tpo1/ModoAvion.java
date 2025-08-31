package com.example.tpo1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class ModoAvion extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        boolean modoAvion= intent.getBooleanExtra("state",false);

        if(modoAvion){
            Toast.makeText(context,"Modo avión activado", Toast.LENGTH_SHORT).show();

            Intent intentLlama = new Intent(Intent.ACTION_DIAL);

            intentLlama.setData(Uri.parse("tel:2664553747"));
            context.startActivity(intentLlama);
        }else{
            Toast.makeText(context,"Modo avión desactivado", Toast.LENGTH_SHORT).show();
        }
    }
}
package com.example.hazi4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class CustomListAdapter extends ArrayAdapter<String> {

    public final Activity context;
    public final String[] nameArray;

    public final String[] currencyArray;
    public final String[] cumparaArray;
    public final String[] vindaArray;
    public final Integer[] imageArray;


    public CustomListAdapter(@NonNull Activity context, int resource, String[] nameArray, String[] currencyArray, String[] cumparaArray, String[] vindaArray, Integer[] imageArray) {
        super(context, resource, nameArray);
        this.context=context;
        this.nameArray = nameArray;
        this.currencyArray = currencyArray;
        this.cumparaArray = cumparaArray;
        this.vindaArray = vindaArray;
        this.imageArray = imageArray;

        class ViewHolder {
            ImageView imageView;
            TextView name;
            TextView currency;
            TextView bid;
            TextView ask;
        }
    }

    public View getView(int position, View view, ViewGroup parent){
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView=inflater.inflate(R.layout.list_item, null,true);

        ImageView image=rowView.findViewById(R.id.imageView2);
        TextView name = rowView.findViewById(R.id.name);
        TextView currency = rowView.findViewById(R.id.currency);
        TextView cump = rowView.findViewById(R.id.bid);
        TextView cumpare = rowView.findViewById(R.id.bit_price);
        TextView vin = rowView.findViewById(R.id.ask);
        TextView vinde = rowView.findViewById(R.id.ask_price);

        image.setImageResource(imageArray[position]);
        name.setText(nameArray[position]);
        currency.setText(currencyArray[position]);
        cump.setText("Cumpara");
        cumpare.setText(cumparaArray[position]);
        vin.setText("Vinde");
        vinde.setText(vindaArray[position]);

        cump.setVisibility(View.GONE);
        cumpare.setVisibility(View.GONE);
        vin.setVisibility(View.GONE);
        vinde.setVisibility(View.GONE);

        return rowView;

    }
}

package com.example.androidexample;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class ListAdapter extends ArrayAdapter<ListItemObject> {

    public ListAdapter(Context context, List<ListItemObject> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Get the data item for this position
        ListItemObject item = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }

        // Lookup view for data population
        TextView itemQuestion = convertView.findViewById(R.id.itemQuestion);
        TextView itemAnswer1 = convertView.findViewById(R.id.itemAns1);
        TextView itemAnswer2 = convertView.findViewById(R.id.itemAns2);
        TextView itemAnswer3 = convertView.findViewById(R.id.itemAns3);
        TextView itemAnswer4 = convertView.findViewById(R.id.itemAns4);
        TextView correct = convertView.findViewById(R.id.itemcorrect);



        // Populate the data into the template view using the data object
        assert item != null;
        itemQuestion.setText("Question: " + item.getQuestion());
        itemAnswer1.setText("Answer 1: " + item.getAnswer1());
        itemAnswer2.setText("Answer 2: " + item.getAnswer2());
        itemAnswer3.setText("Answer 3: " + item.getAnswer3());
        itemAnswer4.setText("Answer 4: " + item.getAnswer4());
        correct.setText("Correct Answer: " + item.getcorrect());


        // Return the completed view to render on screen
        return convertView;
    }
}


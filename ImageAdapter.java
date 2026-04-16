package com.example.motionxapp_0629;

import static com.example.motionxapp_0629.NFTFragment.getId;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import java.util.List;

public class ImageAdapter extends BaseAdapter {

    private Context mContext;
    private List<String> mCollection;

    public ImageAdapter(Context context, List<String> collection) {
        mContext = context;
        mCollection = collection;
    }

    @Override
    public int getCount() {
        return mCollection.size();
    }

    @Override
    public Object getItem(int position) {
        return mCollection.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(mContext);
            convertView = inflater.inflate(R.layout.grid_item_image, parent, false);
            imageView = convertView.findViewById(R.id.imageView);
            convertView.setTag(imageView);
        } else {
            imageView = (ImageView) convertView.getTag();
        }

        String collectionItem = mCollection.get(position);
        int imageId = getImageResourceForCollectionItem(collectionItem);

        if (imageId != -1) {
            imageView.setImageResource(imageId);
        } else {
            imageView.setImageResource(R.drawable.default_image); // Use a default image if no match found
        }

        return convertView;
    }

    private int getImageResourceForCollectionItem(String collectionItem) {
        switch (collectionItem) {
//            case "hot_pink":
//                return R.drawable.hot_pink;
//            case "green":
//                return R.drawable.green;
//            case "petrol_green":
//                return R.drawable.petrol_green;
//            case "blue":
//                return R.drawable.blue;
//            case "deep_purple":
//                return R.drawable.deep_purple;
//            case "purple":
//                return R.drawable.purple;
//            case "pink":
//                return R.drawable.pink;
//            case "red":
//                return R.drawable.red;
//            case "orange":
//                return R.drawable.orange;
//            case "yellow":
//                return R.drawable.yellow;
//            case "christmas_1":
//                return R.drawable.christmas_1;

            default:
                return getId(collectionItem, R.drawable.class);
        }
    }
}

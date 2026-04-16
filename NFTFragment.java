package com.example.motionxapp_0629;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import static androidx.browser.customtabs.CustomTabsClient.getPackageName;

public class NFTFragment extends Fragment {



    private Context mContext;
    private ImageView imageTheChoose;

    private BlinkAnimationViewModel blinkViewModel;//new



    public static int getId(String resourceName, Class<?> c) {
        try {
            Field idField = c.getDeclaredField(resourceName);
            return idField.getInt(idField);
        } catch (Exception e) {
            throw new RuntimeException("No resource ID found for: "
                    + resourceName + " / " + c, e);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_nft, container, false);

        // Find the GridView
        GridView gridView = rootView.findViewById(R.id.gridView);

        // Find the imageTheChoose ImageView
        imageTheChoose = rootView.findViewById(R.id.imageTheChoose);

        // Get the current user's UID
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String userId = currentUser.getUid();

            // Retrieve the selected image from the database
            DatabaseReference selectedImageRef = FirebaseDatabase.getInstance().getReference("users")
                    .child(userId).child("selectedImage");
            selectedImageRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    String selectedImage = dataSnapshot.getValue(String.class);

                    if (selectedImage != null) {
                        int imageId = getImageResourceForCollectionItem(selectedImage);
                        if (imageId != -1) {
                            imageTheChoose.setImageResource(imageId);
                        } else {
                            imageTheChoose.setImageResource(R.drawable.default_image); // Use a default image if no match found
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError databaseError) {
                    // Handle errors
                }
            });

            // Retrieve the user's collection from the database
            DatabaseReference collectionRef = FirebaseDatabase.getInstance().getReference("users")
                    .child(userId).child("collections");

            collectionRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    List<String> collection = new ArrayList<>();

                    for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                        String result = snapshot.child("result").getValue(String.class);
                        collection.add(result);
                    }

                    // Create an adapter and set it to the GridView
                    ImageAdapter adapter = new ImageAdapter(mContext, collection);
                    gridView.setAdapter(adapter);
                    gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            // Get the selected collection item
                            String selectedCollectionItem = (String) parent.getItemAtPosition(position);

                            // Update the selected image in Firebase
                            selectedImageRef.setValue(selectedCollectionItem);

                            // Update the imageTheChoose ImageView with the selected image
                            int imageId = getImageResourceForCollectionItem(selectedCollectionItem);
                            if (imageId != -1) {
                                imageTheChoose.setImageResource(imageId);
                            } else {
                                imageTheChoose.setImageResource(R.drawable.default_image); // Use a default image if no match found
                            }
                        }
                    });
                }

                @Override
                public void onCancelled(@NonNull DatabaseError databaseError) {
                    // Handle errors
                }
            });
        }

        return rootView;
    }

    private int getImageResourceForCollectionItem(String collectionItem) {
        switch (collectionItem) {
            default:
                return getId(collectionItem, R.drawable.class);

        }
    }}

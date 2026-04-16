package com.example.motionxapp_0629;

import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.lang.reflect.Field;

public class HomeFragment extends Fragment {

    private ImageView imageTheChoose;
    private BlinkAnimationViewModel blinkViewModel;



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_home, container, false);





        // Initialize the ViewModel
        blinkViewModel = new ViewModelProvider(requireActivity()).get(BlinkAnimationViewModel.class);

        // Find the imageTheChoose ImageView
        imageTheChoose = rootView.findViewById(R.id.imageTheChoose);

        // Find the breathbtn Button
        Button breathButton = rootView.findViewById(R.id.breathbtn);
        Button flashButton = rootView.findViewById(R.id.flashbtn);

        ImageView headphoneBtn = rootView.findViewById(R.id.headphoneBtn);

        headphoneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create a FragmentTransaction
                FragmentTransaction fragmentTransaction = getParentFragmentManager().beginTransaction();

                // Set custom exit and enter animations for the fragment transition
                fragmentTransaction.setCustomAnimations(
                        R.anim.zoom_in,  // Zoom out animation for current fragment
                        R.anim.zoom_out    // Zoom in animation for the new fragment (optional)
                );

                // Replace the current fragment with NFTFragment
                fragmentTransaction.replace(R.id.frame_layout, new NFTFragment());

                // Add the transaction to the back stack (optional, for back navigation)
                fragmentTransaction.addToBackStack(null);

                // Commit the transaction
                fragmentTransaction.commit();
            }
        });


        // Set an OnClickListener to toggle blinking animation using the ViewModel
        breathButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                blinkViewModel.toggleBlinking();
            }
        });

        // Observe changes in the ViewModel's LiveData
        blinkViewModel.getIsBlinking().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean isBlinking) {
                if (isBlinking) {
                    startBlinkingAnimation();//breathbtn
                } else {
                    stopBlinkingAnimation();
                }
            }
        });

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String userId = currentUser.getUid();

            DatabaseReference selectedImageRef = FirebaseDatabase.getInstance().getReference("users")
                    .child(userId).child("selectedImage");
            selectedImageRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    String selectedImage = dataSnapshot.getValue(String.class);

                    if (selectedImage != null) {
                        int imageId = getImageResourceForCollectionItem(selectedImage);
                        if (imageId != -1) {
                            imageTheChoose.setImageResource(imageId);
                        } else {
                            imageTheChoose.setImageResource(R.drawable.default_image);
                        }
                    }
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
        return getId(collectionItem, R.drawable.class);
    }

    private int getId(String resourceName, Class<?> c) {
        try {
            Field idField = c.getDeclaredField(resourceName);
            return idField.getInt(idField);
        } catch (Exception e) {
            throw new RuntimeException("No resource ID found for: "
                    + resourceName + " / " + c, e);
        }
    }

    private void startBlinkingAnimation() {
        Animation blinkAnimation = createBlinkAnimation();
        imageTheChoose.startAnimation(blinkAnimation);
    }

    private void stopBlinkingAnimation() {
        imageTheChoose.clearAnimation();
        imageTheChoose.setVisibility(View.VISIBLE);
    }

    private Animation createBlinkAnimation() {
        Animation animation = new AlphaAnimation(1.2f, 0.2f);
        animation.setDuration(1200);
        animation.setRepeatMode(Animation.REVERSE);
        animation.setRepeatCount(Animation.INFINITE);
        return animation;
    }


}
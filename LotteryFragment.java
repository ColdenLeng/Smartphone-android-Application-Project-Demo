package com.example.motionxapp_0629;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ServerValue;
import java.util.Random;


public class LotteryFragment extends Fragment {

    private ImageView spinBtn;
    private ImageView wheel;

    private static final String[] sectors = {
            "christmas_1", "christmas_2", "christmas_3", "christmas_4", "christmas_5",
            "christmas_6", "christmas_7", "christmas_8", "christmas_9", "cyberpunk_space_1",
            "cyberpunk_space_10", "cyberpunk_space_2", "cyberpunk_space_3", "cyberpunk_space_4",
            "cyberpunk_space_5", "cyberpunk_space_6", "cyberpunk_space_7", "cyberpunk_space_8",
            "cyberpunk_space_9", "japanese_ukiyo_e_1", "japanese_ukiyo_e_10", "japanese_ukiyo_e_11",
            "japanese_ukiyo_e_2", "japanese_ukiyo_e_3", "japanese_ukiyo_e_4", "japanese_ukiyo_e_5",
            "japanese_ukiyo_e_6", "japanese_ukiyo_e_7", "japanese_ukiyo_e_8", "japanese_ukiyo_e_9",
            "mountain_1", "mountain_10", "mountain_11", "mountain_2", "mountain_3", "mountain_4",
            "mountain_5", "mountain_6", "mountain_7", "mountain_8", "mountain_9", "neon_space_1",
            "neon_space_10", "neon_space_2", "neon_space_3", "neon_space_4", "neon_space_5",
            "neon_space_6", "neon_space_7", "neon_space_8", "neon_space_9", "ocean_1", "ocean_10",
            "ocean_11", "ocean_12", "ocean_2", "ocean_3", "ocean_4", "ocean_5", "ocean_6", "ocean_7",
            "ocean_8", "ocean_9", "pride_1", "pride_2", "pride_3", "pride_4", "pride_5", "pride_6",
            "pride_7", "pride_8", "results", "space_1", "space_2", "space_3", "space_4", "space_15",
            "space_5", "space_6", "space_7", "space_8", "space_9", "x_1", "x_2", "x_3", "x_4", "x_5",
            "x_6", "x_7", "zodiac_1", "zodiac_10", "zodiac_11", "zodiac_12", "zodiac_2", "zodiac_3",
            "zodiac_4", "zodiac_5", "zodiac_6", "zodiac_7", "zodiac_8", "zodiac_9"
    };
    //put the array into the services
    private static final int[] sectorDegrees = new int[sectors.length];
    private static final Random random = new Random();
    private int degree = 0;
    private boolean isSpinning = false;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_lottery, container, false);

        spinBtn = rootView.findViewById(R.id.spinBtn);
        wheel = rootView.findViewById(R.id.wheel);


        getDegreeForSectors();

        // Add any listeners or perform other operations on spinBtn and wheel
        spinBtn.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                if (!isSpinning) {
                    spin();
                    isSpinning = true;
                }

                spinBtn.animate().alpha(0.5f).setDuration(100).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        spinBtn.animate().alpha(1.0f).setDuration(100);
                    }
                });

                spinBtn.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100)
                        .withEndAction(new Runnable() {
                            @Override
                            public void run() {
                                spinBtn.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300);
                                spinBtn.animate().alpha(1.0f).setDuration(100);
                            }
                        });
            }

        });

        return rootView;

    }

    private void spin() {
        degree = random.nextInt(sectors.length);

        RotateAnimation rotateAnimation = new RotateAnimation(0, (360 * sectors.length) + sectorDegrees[degree],
                RotateAnimation.RELATIVE_TO_SELF, 0.5f, RotateAnimation.RELATIVE_TO_SELF, 0.5f);

        rotateAnimation.setDuration(3600);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new DecelerateInterpolator());
        rotateAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                String lotteryResult = sectors[sectors.length - (degree + 1)];
                String imageResult = null;



                if (lotteryResult.equals("light_green")) {
                    imageResult = "Light Green";
                } else if (lotteryResult.equals("green")) {
                    imageResult = "Green";
                } else if (lotteryResult.equals("petrol_green")) {
                    imageResult = "Petrol Green";
                } else if (lotteryResult.equals("light_blue")) {
                    imageResult = "Light Blue";
                } else if (lotteryResult.equals("blue")) {
                    imageResult = "Blue";
                } else if (lotteryResult.equals("deep_purple")) {
                    imageResult = "Dark Purple";
                } else if (lotteryResult.equals("purple")) {
                    imageResult = "Purple";
                } else if (lotteryResult.equals("pink")) {
                    imageResult = "Pink";
                } else if (lotteryResult.equals("hot_pink")) {
                    imageResult = "Hot Pink";
                } else if (lotteryResult.equals("red")) {
                    imageResult = "Red";
                } else if (lotteryResult.equals("orange")) {
                    imageResult = "Orange";
                } else if (lotteryResult.equals("yellow")) {
                    imageResult = "Yellow";
                } else{
                    imageResult = lotteryResult;
                }

                // Display the lottery result to the user
                Toast.makeText(getContext(), "You got " + imageResult + ".", Toast.LENGTH_SHORT).show();


                // Save the lottery result and timestamp to the user's Realtime Database under the category "collections"
                FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                if (currentUser != null) {
                    String userId = currentUser.getUid();
                    DatabaseReference userRef = FirebaseDatabase.getInstance().getReference("users").child(userId);

                    DatabaseReference collectionRef = userRef.child("collections").push();
                    collectionRef.child("result").setValue(lotteryResult);
                    collectionRef.child("timestamp").setValue(ServerValue.TIMESTAMP);
                }

                isSpinning = false;

                showResultDialog(lotteryResult);
            }

            private void showResultDialog(String lotteryResult) {
                Dialog dialog = new Dialog(requireContext());
                dialog.setContentView(R.layout.dialog_lottery_result);

                ImageView resultImageView = dialog.findViewById(R.id.resultImageView);
                int resourceId = getResources().getIdentifier(
                        lotteryResult, "drawable", requireContext().getPackageName());
                if (resourceId != 0) {
                    resultImageView.setImageResource(resourceId);
                }

                dialog.show();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        wheel.startAnimation(rotateAnimation);
    }



    private void getDegreeForSectors() {
        int sectorDegree = 360 / sectors.length;

        for (int i = 0; i < sectors.length; i++) {
            sectorDegrees[i] = (i + 1) * sectorDegree;
        }
    }

    // Other fragment methods and code...
}
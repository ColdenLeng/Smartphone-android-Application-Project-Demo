package com.example.motionxapp_0629;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class BlinkAnimationViewModel extends ViewModel {
    private MutableLiveData<Boolean> isBlinking = new MutableLiveData<>(false);

    public LiveData<Boolean> getIsBlinking() {
        return isBlinking;
    }

    public void toggleBlinking() {
        isBlinking.setValue(!isBlinking.getValue());
    }
}

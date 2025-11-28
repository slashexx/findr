package com.findr.app;

public interface OnImageUploadCallback {
    void onSuccess(String imageUrl);

    void onFailure();
}

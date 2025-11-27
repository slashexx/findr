package com.finder.lofo;

public interface OnImageUploadCallback {
    void onSuccess(String imageUrl);

    void onFailure();
}

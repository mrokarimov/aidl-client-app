package com.ozodbek.aidlserverapp;

interface IInstallCallback {
    void onProgress(int percent);
    void onSuccess(String packageName);
    void onError(int code, String message);
}

package com.ozodbek.aidlserverapp;

import com.ozodbek.aidlserverapp.AppInfo;
import com.ozodbek.aidlserverapp.IInstallCallback;

interface IAppService {

    void connect(String clientId);

    List<AppInfo> getRecommendedApps();

    void installApp(String packageName, IInstallCallback callback);

    void launchApp(String packageName);
}

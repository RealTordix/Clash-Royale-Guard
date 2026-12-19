package ir.shayan.crguard;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.provider.Settings;
import com.getcapacitor.*;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "Guard")
public class GuardPlugin extends Plugin {
    private static final String GAME = "com.supercell.clashroyale";

    @PluginMethod public void status(PluginCall call) {
        try {
            ConnectivityManager cm = getContext().getSystemService(ConnectivityManager.class);
            NetworkCapabilities caps = cm.getNetworkCapabilities(cm.getActiveNetwork());
            JSObject result = new JSObject();
            result.put("vpn", caps != null && caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN));
            call.resolve(result);
        } catch (RuntimeException e) {
            call.reject("VPN status unavailable");
        }
    }

    @PluginMethod public void settings(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            try {
                getActivity().startActivity(new Intent(Settings.ACTION_VPN_SETTINGS));
                call.resolve();
            } catch (RuntimeException e) {
                call.reject("Settings unavailable");
            }
        });
    }

    @PluginMethod public void launch(PluginCall call) {
        if (!Boolean.TRUE.equals(call.getBoolean("confirmed"))) {
            call.reject("Confirmation required");
            return;
        }
        getActivity().runOnUiThread(() -> {
            try {
                Intent intent = getActivity().getPackageManager().getLaunchIntentForPackage(GAME);
                if (intent == null) {
                    call.reject("Missing", "MISSING");
                    return;
                }
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                getActivity().startActivity(intent);
                call.resolve();
                getActivity().finishAndRemoveTask();
            } catch (RuntimeException e) {
                call.reject("Launch failed");
            }
        });
    }

    @PluginMethod public void exit(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            call.resolve();
            getActivity().finishAndRemoveTask();
        });
    }
}

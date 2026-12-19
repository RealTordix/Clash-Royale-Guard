package ir.shayan.crguard;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override public void onCreate(Bundle state) {
        registerPlugin(GuardPlugin.class);
        super.onCreate(state);
    }
}

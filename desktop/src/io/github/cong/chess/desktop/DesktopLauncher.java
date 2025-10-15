package io.github.cong.chess.desktop;

import arc.backend.sdl.SdlApplication;
import arc.backend.sdl.SdlConfig;
import io.github.cong.chess.Something;

public class DesktopLauncher {
    public static void main(String[] arg){
        new SdlApplication(new Something(), new SdlConfig(){{
            title = "Something";
            maximized = true;
            disableAudio = false;
            vSyncEnabled = true;
        }});
    }
}
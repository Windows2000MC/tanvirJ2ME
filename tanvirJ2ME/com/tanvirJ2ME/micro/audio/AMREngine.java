
//tanvirJ2ME API
//An optional J2ME API for easy coding in 'janky' ways
//'audio' package for basic audio engines
//Reqires JSR-135 MMAPI (Mobile Media API) to work
//Public AMR Engine (.amr)
//Tanvir Islam
//Windows2000MC
//Protected under GPL-3.0 Licence

package com.tanvirJ2ME.micro.audio;

import javax.microedition.media.*;
import java.io.*;

public final class AMREngine {

private Player amrPlayer;

public AMREngine() {}

public void playPublicAMR(String PublicLocator, int Loop) {
String locate=PublicLocator;
int setloop=Loop;
playAmr(locate, setloop);
}

public void stopPublicAMR() {
stopAmr();
cleanUpPlayer();
}

private void playAmr(String locator, int setMainLoop) {
try {
stopAmr();
InputStream is = getClass().getResourceAsStream(locator);
if (is == null) {
stopAmr();
}
amrPlayer = Manager.createPlayer(is, "audio/amr");
amrPlayer.realize();
amrPlayer.prefetch();
amrPlayer.setLoopCount(setMainLoop);
amrPlayer.start();
} catch (Exception e) {}
}

private void stopAmr() {
try {
if (amrPlayer != null) {
if (amrPlayer.getState() == Player.STARTED) {
amrPlayer.stop();
}
amrPlayer.deallocate();
amrPlayer.close();
amrPlayer = null;
}
} catch (Exception e) {}
}

private void cleanUpPlayer() {
if (amrPlayer != null) {
amrPlayer.close();
amrPlayer = null;
}
}
}























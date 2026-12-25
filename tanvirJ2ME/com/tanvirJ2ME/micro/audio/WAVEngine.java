
//tanvirJ2ME API
//An optional J2ME API for easy coding in 'janky' ways
//'audio' package for basic audio engines
//Reqires JSR-135 MMAPI (Mobile Media API) to work
//Public WAV Engine (.wav)
//Tanvir Islam
//Windows2000MC
//Protected under GPL-3.0 Licence

package com.tanvirJ2ME.micro.audio;

import javax.microedition.media.*;
import java.io.*;

public final class WAVEngine {

private Player wavePlayer;

public WAVEngine() {}

public void playPublicWAVE(String PublicLocator, int Loop) {
String locate=PublicLocator;
int setloop=Loop;
playWave(locate, setloop);
}

public void stopPublicWAVE() {
stopWave();
cleanUpPlayer();
}

private void playWave(String locator, int setMainLoop) {
try {
stopWave();
InputStream is = getClass().getResourceAsStream(locator);
if (is == null) {
stopWave();
}
wavePlayer = Manager.createPlayer(is, "audio/wav");
wavePlayer.realize();
wavePlayer.prefetch();
wavePlayer.setLoopCount(setMainLoop);
wavePlayer.start();
} catch (Exception e) {}
}

private void stopWave() {
try {
if (wavePlayer != null) {
if (wavePlayer.getState() == Player.STARTED) {
wavePlayer.stop();
}
wavePlayer.deallocate();
wavePlayer.close();
wavePlayer = null;
}
} catch (Exception e) {}
}

private void cleanUpPlayer() {
if (wavePlayer != null) {
wavePlayer.close();
wavePlayer = null;
}
}
}
























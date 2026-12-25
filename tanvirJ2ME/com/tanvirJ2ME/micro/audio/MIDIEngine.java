
//tanvirJ2ME API
//An optional J2ME API for easy coding in 'janky' ways
//'audio' package for basic audio engines
//Reqires JSR-135 MMAPI (Mobile Media API) to work
//Public MIDI Engine (.mid)
//Tanvir Islam
//Windows2000MC
//Protected under GPL-3.0 Licence

package com.tanvirJ2ME.micro.audio;

import javax.microedition.media.*;
import java.io.*;

public final class MIDIEngine {

private Player midiPlayer;

public MIDIEngine() {}

public void playPublicMIDI(String PublicLocator, int Loop) {
String locate=PublicLocator;
int setloop=Loop;
playMidi(locate, setloop);
}

public void stopPublicMIDI() {
stopMidi();
cleanUpPlayer();
}

private void playMidi(String locator, int setMainLoop) {
try {
stopMidi();
InputStream is = getClass().getResourceAsStream(locator);
if (is == null) {
stopMidi();
}
midiPlayer = Manager.createPlayer(is, "audio/midi");
midiPlayer.realize();
midiPlayer.prefetch();
midiPlayer.setLoopCount(setMainLoop);
midiPlayer.start();
} catch (Exception e) {}
}

private void stopMidi() {
try {
if (midiPlayer != null) {
if (midiPlayer.getState() == Player.STARTED) {
midiPlayer.stop();
}
midiPlayer.deallocate();
midiPlayer.close();
midiPlayer = null;
}
} catch (Exception e) {}
}

private void cleanUpPlayer() {
if (midiPlayer != null) {
midiPlayer.close();
midiPlayer = null;
}
}
}























# com.tanvirJ2ME.micro
An optional J2ME API package/wrapper for easy coding in 'janky' ways.

# This API package contains (v1.0) -

1. tanvirJ2ME-135 (Audio) - This optional JSR is used for audio output or sound. Supported sound file extensions - .mid, .wav or .wave, .amr
Also this JSR may be useful for adding sounds on games

2. com.tanvirJ2ME.micro.until.Lang - This class file for loading strings from text file to code. Useful for adding Multiple Languages in a single J2ME application without messing the source code

# How to code?

To start, see the list of source files to see how it's done!

1. [CodingAudio.java](CodingAudio.java)
2. [CodingLang.java](CodingLang.java) and [en.txt](/res/en.txt)

# Development
Coded on J2ME SDK Mobile

# Setup

You can easily set and use this API by copy the "com" folder to JAR-Archive root directory. When you are coding your j2me application with this API, make sure you are using the raw source code version.

# Minimum Requirements

1. tanvirJ2ME-135 (Audio) -

Reqires JSR-135 MMAPI (Mobile Media API) with audio/midi, audio/wav, audio/amr to use (can be separated).

2. com.tanvirJ2ME.micro.until.Lang -

Requires CLDC to work.

# 🎹 Stringed Instrument Player

This Java project simulates stringed instruments such as **pianos**, **electric pianos**, and **harpsichords**. Users can either play freely using the keyboard or play songs from input files. Each instrument models wires that can be struck to produce sound.

---

## Features

### 1. Instrument Simulation
- **StringedInstrument** is the base class for instruments with multiple wires.
- **Wire** objects represent individual strings and produce sound when struck.
- Subclasses include:
  - `Piano` – 36 to 88 wires, simulating a piano
  - `ElectricPiano` – customizable electric piano sound
  - `Harpsichord` – harpsichord sound simulation

### 2. Play Modes
- **Free Play Mode (`fp`)**:  
  Users can press keyboard keys mapped to specific wires and play the instrument in real-time.
- **File Play Mode (`fi`)**:  
  Reads a text file containing a song (note names) and plays the song automatically.

### 3. Realistic Sound Generation
- Each `Wire` has a `sample()` method and can be struck via `strikeWire()`.
- `StringedInstrument.play()` calculates the sum of all wire samples and plays it using `StdAudio`.

---

## Classes Overview

| Class | Description |
|-------|-------------|
| `StringedInstrument` | Base class managing an ArrayList of wires and sound calculation. |
| `Wire` | Represents a single string/wire, has methods for striking and sampling. |
| `Piano` | Subclass of `StringedInstrument`, specifically for piano wires. |
| `Player` | Main entry point, handles user menu, instrument selection, and play modes. |
| `NoteConverter` | Utility class to convert note strings to wire numbers. |
| `StdAudio` | Utility class for audio playback. |
| `StdDraw` | Provides a simple interface for graphical free play mode. |

---

## How to Use

1. **Clone the repository**:

```bash
git clone https://github.com/yourusername/stringed-instrument-player.git
javac *.java
java Player

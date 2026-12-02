// src/main/java/Main.java

import java.util.ArrayList;
import java.util.List;

enum State {
    STOPPED,
    PLAYING,
    PAUSED;
}

class MediaTrack {
    final String id;
    final String title;
    final long durationMs;

    MediaTrack(String id, String title, long durationMs) {
        if (durationMs < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        this.id = id != null ? id : "";
        this.title = title != null ? title : "";
        this.durationMs = durationMs;
    }
}

class Playlist {
    private final List<MediaTrack> tracks;

    Playlist() {
        this.tracks = new ArrayList<>();
    }

    void add(MediaTrack t) {
        if (t == null) {
            throw new IllegalArgumentException("Track cannot be null");
        }
        tracks.add(t);
    }

    int size() {
        return tracks.size();
    }

    MediaTrack get(int idx) {
        return tracks.get(idx);
    }

    List<MediaTrack> all() {
        return new ArrayList<>(tracks);
    }
}

class DeterministicClock {
    private long nowMs;

    DeterministicClock() {
        this.nowMs = 0L;
    }

    long now() {
        return nowMs;
    }

    void reset() {
        nowMs = 0L;
    }

    long advance(long deltaMs) {
        if (deltaMs < 0) {
            throw new IllegalArgumentException("Delta cannot be negative");
        }
        nowMs += deltaMs;
        return nowMs;
    }
}

class Player {
    private Playlist playlist;
    private int currentIndex;
    private State state;
    private long positionMs;
    private int volume;
    private boolean muted;

    Player(Playlist pl) {
        this.playlist = pl;
        this.currentIndex = -1; // Indicating no track selected initially
        this.state = State.STOPPED;
        this.positionMs = 0L;
        this.volume = 50; // Default volume
        this.muted = false;
    }

    State getState() {
        return state;
    }

    void play() {
        if (playlist.size() > 0) {
            if (currentIndex == -1) {
                currentIndex = 0; // Select the first track
            }
            state = State.PLAYING;
        }
    }

    void pause() {
        if (state == State.PLAYING) {
            state = State.PAUSED;
        }
    }

    void stop() {
        state = State.STOPPED;
        currentIndex = -1; // Unselect track
        positionMs = 0L;
    }

    long getPositionMs() {
        return positionMs;
    }

    long getDurationMs() {
        return currentIndex >= 0 ? playlist.get(currentIndex).durationMs : 0L;
    }

    MediaTrack getCurrentTrack() {
        return currentIndex >= 0 ? playlist.get(currentIndex) : null;
    }

    int getCurrentIndex() {
        return currentIndex;
    }

    long seek(long targetMs) {
        long clampedPosition = Math.max(0, Math.min(getDurationMs(), targetMs));
        positionMs = clampedPosition;

        // Auto stop if we've seeked passed the end of a playing or paused track
        if (state != State.STOPPED && clampedPosition >= getDurationMs()) {
            state = State.STOPPED;
            currentIndex = -1; // Unselect track
            positionMs = 0L;
        }

        return positionMs;
    }

    boolean next() {
        if (currentIndex < playlist.size() - 1) {
            currentIndex++;
            state = State.STOPPED;
            positionMs = 0L;
            return true;
        }
        return false;
    }

    boolean previous() {
        if (currentIndex > 0) {
            currentIndex--;
            state = State.STOPPED;
            positionMs = 0L;
            return true;
        }
        return false;
    }

    void tick(long deltaMs) {
        if (state == State.PLAYING) {
            if (positionMs + deltaMs < getDurationMs()) {
                positionMs += deltaMs;
            } else {
                seek(getDurationMs());
            }
        }
    }

    void setVolume(int v) {
        volume = Math.max(0, Math.min(100, v));
    }

    int getVolume() {
        return volume;
    }

    void mute() {
        muted = true;
    }

    void unmute() {
        muted = false;
    }

    boolean isMuted() {
        return muted;
    }

    int getEffectiveVolume() {
        return muted ? 0 : volume;
    }
}

public class Main {

    // <<runtime-entry>>
    public static void main(String[] args) {
        // Demo usage of Player
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "DemoTrack1", 1000));
        playlist.add(new MediaTrack("t2", "DemoTrack2", 2000));

        Player player = new Player(playlist);
        player.play(); // Should play the first track
        player.tick(500); // Advance position in first track
        player.stop(); // Should stop playing the first track
    }
}
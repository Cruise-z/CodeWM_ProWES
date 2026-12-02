// src/main/java/Main.java

import java.util.ArrayList;
import java.util.List;

enum State {
    STOPPED,
    PLAYING,
    PAUSED;
}

class MediaTrack {
    private String id;
    private String title;
    private long durationMs;

    public MediaTrack(String id, String title, long durationMs) {
        this.id = id;
        this.title = title;
        this.durationMs = durationMs;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public long getDurationMs() {
        return durationMs;
    }
}

class Playlist {
    private List<MediaTrack> tracks;

    public Playlist() {
        this.tracks = new ArrayList<>();
    }

    public void add(MediaTrack t) {
        tracks.add(t);
    }

    public int size() {
        return tracks.size();
    }

    public MediaTrack get(int idx) {
        return tracks.get(idx);
    }

    public List<MediaTrack> all() {
        return new ArrayList<>(tracks);
    }
}

class DeterministicClock {
    private long nowMs;

    public DeterministicClock() {
        this.nowMs = 0;
    }

    public long now() {
        return nowMs;
    }

    public void reset() {
        nowMs = 0;
    }

    public long advance(long deltaMs) {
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

    public Player(Playlist pl) {
        this.playlist = pl;
        this.currentIndex = 0;
        this.state = State.STOPPED;
        this.positionMs = 0;
        this.volume = 50; // Default volume
        this.muted = false;
    }

    public State getState() {
        return state;
    }

    public void play() {
        if (currentIndex < playlist.size() && currentState != State.PLAYING) {
            state = State.PLAYING;
        }
    }

    public void pause() {
        if (state == State.PLAYING) {
            state = State.PAUSED;
        }
    }

    public void stop() {
        state = State.STOPPED;
        positionMs = 0; // Reset position when stopped
    }

    public long getPositionMs() {
        return positionMs;
    }

    public long getDurationMs() {
        return currentIndex < playlist.size() ? playlist.get(currentIndex).getDurationMs() : 0;
    }

    public MediaTrack getCurrentTrack() {
        return currentIndex < playlist.size() ? playlist.get(currentIndex) : null;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public long seek(long targetMs) {
        long clampedPosition = Math.max(0, Math.min(getDurationMs(), targetMs));
        positionMs = clampedPosition;

        // Automatically stop if seek beyond the end of the track
        if (positionMs >= getDurationMs()) {
            state = State.STOPPED;
            positionMs = getDurationMs();
        }

        return positionMs;
    }

    public boolean next() {
        if (currentIndex < playlist.size() - 1) {
            currentIndex++;
            state = State.STOPPED;
            positionMs = 0; // Reset position when moving to the next track
            return true;
        }
        return false;
    }

    public boolean previous() {
        if (currentIndex > 0) {
            currentIndex--;
            state = State.STOPPED;
            positionMs = 0; // Reset position when moving to the previous track
            return true;
        }
        return false;
    }

    public void tick(long deltaMs) {
        if (state == State.PLAYING) {
            positionMs = Math.min(positionMs + deltaMs, getDurationMs());

            // Automatically stop if reached the end of the track
            if (positionMs >= getDurationMs()) {
                state = State.STOPPED;
            }
        }
    }

    public void setVolume(int v) {
        volume = Math.max(0, Math.min(100, v));
    }

    public int getVolume() {
        return volume;
    }

    public void mute() {
        muted = true;
    }

    public void unmute() {
        muted = false;
    }

    public boolean isMuted() {
        return muted;
    }

    public int getEffectiveVolume() {
        return muted ? 0 : volume;
    }
}

public class Main {

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));

        Player player = new Player(playlist);
        player.play();          // Play the first track
        player.tick(500);        // Advance the player 500ms
        player.seek(950);        // Attempt to seek past end of track
        player.stop();          // Stop playback
        player.setVolume(120);   // Attempt to set volume too high, clamp to 100
        player.setVolume(-5);    // Attempt to set volume too low, clamp to 0
        player.mute();
        player.unmute();
        player.next();          // Go to the second track
        player.previous();      // Go back to the first track
        // Additional operations as needed
    }
}
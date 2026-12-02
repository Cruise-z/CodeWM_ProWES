
import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entrypoint: demonstrates Player usage and state transitions
    public static void main(String[] args) {
        // Create and configure a playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo track 2", 1500));

        // Create and configure a player with the playlist
        Player player = new Player(playlist);
        player.setVolume(50);

        // Play, tick, stop demonstration
        player.play(); // Player state transitions from STOPPED -> PLAYING
        player.tick(500); // Advances positionMs by 500ms
        player.stop(); // Player state transitions from PLAYING -> STOPPED

        // Additional interactions can be demonstrated as needed
    }

    // Domain Entity: Media metadata
    public static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration ms cannot be negative");
            }
            this.id = id != null ? id.trim() : "";
            this.title = title != null ? title.trim() : "";
            this.durationMs = durationMs;
        }
    }

    // Domain Entity: Ordered collection of MediaTracks
    public static class Playlist {
        private List<MediaTrack> tracks;

        public Playlist() {
            tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new NullPointerException("Track to be added must not be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Pure Utility Class: Explicitly controlled deterministic clock
    public static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            nowMs = 0L;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Pure Logic: State machine handling STOPPED/PLAYING/PAUSED transitions
    //              Tick-driven progression, seek, navigation, volume rules
    public static class Player {
        public static enum State {
            STOPPED,
            PLAYING,
            PAUSED;
        }

        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new NullPointerException("Playlist to be assigned must not be null");
            }
            playlist = pl;
            currentIndex = 0; // Defaults to the beginning
            state = State.STOPPED; // Initial player state upon creation is STOPPED
            positionMs = 0; // Player initially at position zero
            volume = 50; // Medium volume as a default
            muted = false; // Player initially unmuted
        }

        public State getState() {
            return state;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // Return null if playlist is empty or index out-of-bounds
            }
            return playlist.get(currentIndex);
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return 0; // Return 0ms for duration when there is no track
            }
            return currentTrack.durationMs;
        }

        public long getPositionMs() {
            if (state == State.PLAYING) {
                return positionMs;
            }
            // When player is stopped or paused, return last known positionMs:
            // This ensures consistency even if player pauses and resumes
            // without repositioning
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0; // Return 0ms for duration when there is no track
            }
            MediaTrack currentTrack = getCurrentTrack();
            if (positionMs > currentTrack.durationMs) {
                return currentTrack.durationMs; // Ensure position clamps within track length
            }
            return positionMs;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public int getEffectiveVolume() {
            if (muted) {
                return 0; // Effective volume is zero if player muted regardless of actual setting
            }
            return Math.max(0, Math.min(100, volume));
        }

        public int getVolume() {
            return Math.max(0, Math.min(100, volume));
        }

        public boolean play() {
            if (playlist.size() == 0) {
                return false; // Cannot start playback with no tracks available in playlist
            }
            if (state == State.PLAYING) {
                return true; // Already in playing state
            }
            state = State.PLAYING;
            // Ensure positionMs is within valid track boundaries:
            MediaTrack currentTrack = getCurrentTrack();
            if (positionMs < 0) {
                positionMs = 0; // Prevent seeking backwards beyond the start of a track
            }
            if (positionMs > currentTrack.durationMs) {
                positionMs = currentTrack.durationMs; // Prevent seeking past end-of-track
            }
            // Return true to indicate success
            return true;
        }

        public boolean stop() {
            if (state == State.STOPPED) {
                return true; // Already in stop state
            }
            state = State.STOPPED;
            currentIndex = 0; // Resets back to the start of playlist upon stopping
            positionMs = 0; // Resets back to the start of a track
            // Return true to indicate success
            return true;
        }

        public boolean pause() {
            if (state == State.PAUSED) {
                return true; // Already in pause state
            }
            if (state == State.STOPPED) {
                return true; // Transitioning directly from stopped to pause has no effect
            }
            state = State.PAUSED;
            // Return true to indicate success
            return true;
        }

        public boolean next() {
            if (playlist.size() > (currentIndex + 1)) {
                currentIndex++;
            }
            state = State.STOPPED; // Change player state to STOPPED upon navigation
            positionMs = 0; // Player resets position whenever the track changes
            // Return true to indicate success
            return true;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
            }
            state = State.STOPPED; // Change player state to STOPPED upon navigation
            positionMs = 0; // Player resets position whenever the track changes
            // Return true to indicate success
            return true;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (state == State.STOPPED) {
                return positionMs; // Seeking in stop state has no effect
            }
            if (targetMs < 0) {
                targetMs = 0; // Prevent seeking backwards beyond the start of a track
            }
            if (targetMs > currentTrack.durationMs) {
                targetMs = currentTrack.durationMs; // Prevent seeking past end-of-track
            }
            if (targetMs != positionMs) {
                positionMs = targetMs;
            }
            // Return current value to indicate success
            return positionMs;
        }

        public long tick(long deltaMs) {
            if (state != State.PLAYING) {
                return positionMs; // Time ticks do not progress when playback not in playing state
            }
            if (deltaMs < 0) {
                deltaMs = 0; // Prevent backward progression of playtime, though unlikely
            }
            MediaTrack currentTrack = getCurrentTrack();
            if ((positionMs + deltaMs) >= currentTrack.durationMs) {
                deltaMs = currentTrack.durationMs - positionMs; // Progress exactly to end-of-track
                stop(); // Automatically stop player when playback completes
            }
            if (deltaMs != 0) {
                positionMs = positionMs + deltaMs;
            }
            // Return current value to indicate success
            return positionMs;
        }

        public boolean setVolume(int volume) {
            if (volume > 100) {
                volume = 100; // Upper bound for volume is 100%
            }
            if (volume < 0) {
                volume = 0; // Lower bound for volume is 0%
            }
            if (this.volume == volume) {
                return true; // Already set to desired volume
            }
            this.volume = volume; // Update internal volume
            // Return true to indicate success
            return true;
        }

        public boolean mute() {
            if (muted) {
                return true; // Already muted, nothing changes here
            }
            muted = true; // Toggle the mute state to true (muted)
            // Return true to indicate success
            return true;
        }

        public boolean unmute() {
            if (!muted) {
                return true; // Already unmuted, nothing changes here
            }
            muted = false; // Toggle the mute state to false (not muted anymore)
            // Return true to indicate success
            return true;
        }

        public boolean isMuted() {
            return muted;
        }
    }
}
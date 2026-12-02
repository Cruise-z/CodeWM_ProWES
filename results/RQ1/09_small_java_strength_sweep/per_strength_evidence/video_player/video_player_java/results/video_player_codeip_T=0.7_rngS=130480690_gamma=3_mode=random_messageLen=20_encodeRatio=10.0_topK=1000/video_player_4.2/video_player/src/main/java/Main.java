
import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entrypoint: demonstrates Player usage and state transitions
    public static void main(String[] args) {
        // Create and configure a playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        
        // Initialize player with playlist
        Player player = new Player(playlist);
        
        // Play, progress by some ms, then stop
        player.play();
        player.tick(500);
        player.stop();

        // Additional usage for testing
        // player.seek(1000000000); // Out of bounds seek
        // player.next(); // Try to go to the next track
        // player.previous(); // Try to go to the previous track
        // player.setVolume(120); // Out of bounds volume
        // player.mute();
        // player.unmute();
        // player.getCurrentTrack();
        // player.getCurrentIndex();
        // player.isMuted();
        // player.getEffectiveVolume();
        // player.getSize(); // Get number of tracks in playlist

        // Return cleanly without user input or side effects
    }

    // Data structure for media metadata
    public static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id != null ? id : "";
            this.title = title != null ? title : "";
            this.durationMs = durationMs;
        }
    }

    // Data structure for an ordered list of MediaTracks
    public static class Playlist {
        private List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track cannot be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Explicit, test-controlled time progression utilities
    public static class DeterministicClock {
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
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Enum for Player state transitions
    public static enum State {
        STOPPED,
        PLAYING,
        PAUSED;
    }

    // Headless deterministic playback with state transitions
    public static class Player {
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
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
            if (state != State.PLAYING) {
                setState(State.PLAYING);
                updatePositionIfNecessary();
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                setState(State.PAUSED);
                updatePositionIfNecessary();
            }
        }

        public void stop() {
            setState(State.STOPPED);
            currentIndex = 0; // Reset index on stop
            positionMs = 0; // Reset position on stop
            muted = false; // Unmute on stop
            volume = 50; // Reset volume on stop
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                return currentTrack.durationMs;
            }
            return 0; // Return 0 for empty playlist
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < playlist.size() && playlist.size() > 0) {
                return playlist.get(currentIndex);
            }
            return null; // Return null if no track or invalid index
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0; // Clamp to 0ms
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs(); // Clamp to duration
            }
            if (targetMs != positionMs) {
                setPositionMs(targetMs);
                updatePositionIfNecessary();
            }
            if (targetMs == getDurationMs()) {
                setState(State.STOPPED); // Auto stop at the end-of-track
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentStateBeforeNavigation();
                currentIndex++;
                setPositionMs(0);
                setState(State.PLAYING);
                return true;
            }
            setState(State.STOPPED);
            currentIndex = playlist.size() - 1; // Stay at last track
            setPositionMs(0);
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentStateBeforeNavigation();
                currentIndex--;
                setPositionMs(0);
                setState(State.PLAYING);
                return true;
            }
            setState(State.STOPPED);
            currentIndex = 0; // Stay at first track
            setPositionMs(0);
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING && deltaMs >= 0) {
                setPositionMs(positionMs + deltaMs);
                updatePositionIfNecessary();
            }
        }

        public void setVolume(int v) {
            if (v > 100) {
                v = 100; // Clamp to 100%
            }
            if (v < 0) {
                v = 0; // Clamp to 0%
            }
            if (volume != v) {
                volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            if (!muted) {
                muted = true;
            }
        }

        public void unmute() {
            if (muted) {
                muted = false;
            }
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            if (muted) {
                return 0; // Effective volume is 0 when muted
            }
            return volume; // Effective volume is the actual set volume
        }

        // Helper function to update the state based on the player position
        private void updatePositionIfNecessary() {
            if (positionMs < 0) {
                setPositionMs(0);
                setState(State.STOPPED);
                return;
            }
            if (positionMs >= getDurationMs()) {
                setPositionMs(0);
                setState(State.STOPPED);
                return;
            }
        }

        // Helper function to update the state during navigation
        private void currentStateBeforeNavigation() {
            if (state != State.STOPPED) {
                setState(State.STOPPED);
                setPositionMs(0);
            }
        }

        // Helper function to safely update the player position in milliseconds
        private void setPositionMs(long ms) {
            if (positionMs != ms && ms <= getDurationMs() && ms >= 0) {
                this.positionMs = ms;
            }
        }

        // Helper function to safely update the player state
        private void setState(State s) {
            if (this.state != s && s != null) {
                this.state = s;
            }
        }
    }
}
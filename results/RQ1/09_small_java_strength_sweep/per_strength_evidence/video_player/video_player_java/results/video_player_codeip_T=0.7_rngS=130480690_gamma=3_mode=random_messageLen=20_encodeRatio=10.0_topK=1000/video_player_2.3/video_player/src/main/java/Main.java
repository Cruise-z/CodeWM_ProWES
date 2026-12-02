import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entrypoint: minimal demo wiring in main(); no IO; returns cleanly
    public static void main(String[] args) {
        // Create a playlist and add media tracks
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Play the player, advance time, then stop
        player.play();
        player.tick(500);
        player.stop();

        // Additional checks can be done here for testing purposes
    }

    // Media metadata entity: MediaTrack(id, title, durationMs>=0)
    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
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

    // Playlist model: ordered list of MediaTrack; simple accessors; Player holds current index
    public static class Playlist {
        private final List<MediaTrack> tracks;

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
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // DeterministicClock: explicit, test-controlled time progression utilities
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

    // Player state machine: STOPPED/PLAYING/PAUSED transitions; tick-driven progression;
    // seek clamping; end-of-track stop
    public static class Player {
        private final Playlist playlist;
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
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                return; // Cannot play an empty playlist
            }
            state = State.PLAYING;
        }

        public void pause() {
            state = State.PAUSED;
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() == 0) {
                return 0; // No tracks mean zero duration
            }
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // Out of bounds track
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0; // Clamp to 0ms
            } else {
                long durationMs = getDurationMs();
                if (targetMs > durationMs) {
                    targetMs = durationMs; // Clamp to duration
                }
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false; // Already on last track
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false; // Already on first track
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs < 0) {
                return; // Only progress when playing and delta is non-negative
            }
            long newPosition = positionMs + deltaMs;
            long durationMs = getDurationMs();
            if (newPosition >= durationMs) {
                positionMs = durationMs; // Clamp to end of track
                state = State.STOPPED; // Auto-stop at end-of-track
            } else {
                positionMs = newPosition; // Update position
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0; // Clamp to 0%
            } else if (v > 100) {
                v = 100; // Clamp to 100%
            }
            volume = v;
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
            return muted ? 0 : volume; // Effective volume is 0 when muted
        }
    }

    // Enum representing possible states of the player
    public enum State {
        STOPPED,
        PLAYING,
        PAUSED;
    }
}
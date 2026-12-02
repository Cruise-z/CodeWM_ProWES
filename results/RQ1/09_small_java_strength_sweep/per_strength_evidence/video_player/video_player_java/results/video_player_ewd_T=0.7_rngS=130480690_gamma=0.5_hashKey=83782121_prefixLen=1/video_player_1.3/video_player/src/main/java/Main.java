import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 30000); // 30 seconds
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 45000); // 45 seconds
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        Player player = new Player(playlist);

        // Demonstrate player operations
        player.play();
        player.tick(10000); // Play for 10 seconds
        player.seek(25000); // Seek to 25 seconds
        player.pause();
        player.next(); // Move to next track
        player.setVolume(50);
        player.mute();
        player.unmute();
        player.stop();
    }

    // Media track entity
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

    // Playlist model
    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            if (track == null) {
                throw new IllegalArgumentException("Track cannot be null");
            }
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Deterministic clock utility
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

    // Player state machine
    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = -1; // No track selected initially
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                return; // No tracks to play
            }
            if (currentIndex == -1) {
                currentIndex = 0; // Start from the first track
            }
            state = State.PLAYING;
        }

        public void pause() {
            if (state != State.STOPPED) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentIndex = -1; // Reset track selection
            positionMs = 0; // Reset position
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0; // No current track
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null; // No current track
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0;
            } else if (currentIndex != -1 && targetMs > playlist.get(currentIndex).getDurationMs()) {
                targetMs = playlist.get(currentIndex).getDurationMs();
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                stop();
                return false;
            }
            currentIndex++;
            positionMs = 0;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public boolean previous() {
            if (currentIndex <= 0) {
                stop();
                return false;
            }
            currentIndex--;
            positionMs = 0;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || currentIndex == -1) {
                return; // No progression if not playing or no current track
            }
            positionMs += deltaMs;
            long durationMs = playlist.get(currentIndex).getDurationMs();
            if (positionMs >= durationMs) {
                positionMs = durationMs;
                state = State.STOPPED; // Auto-stop at end of track
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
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

    // Player states enumeration
    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
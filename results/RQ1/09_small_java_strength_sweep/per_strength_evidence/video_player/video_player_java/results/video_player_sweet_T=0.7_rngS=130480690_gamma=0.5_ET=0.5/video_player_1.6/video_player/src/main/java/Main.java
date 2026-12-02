import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstration wiring
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
    }

    static class MediaTrack {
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

    static class Playlist {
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
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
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

    static class Player {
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
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume set to 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                return; // Cannot play an empty playlist
            }
            if (currentIndex < 0) {
                currentIndex = 0; // Start playing from the first track
            }
            state = State.PLAYING;
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentIndex = -1; // Reset current index
            positionMs = 0L;   // Reset position
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0L; // No current track
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // No current track
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return positionMs; // No current track to seek
            }
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(targetMs, duration));
            if (positionMs >= duration) {
                stop(); // End of track, stop playback
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < 0 || currentIndex >= playlist.size() - 1) {
                return false; // No next track
            }
            currentIndex++;
            positionMs = 0L;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public boolean previous() {
            if (currentIndex <= 0) {
                return false; // No previous track
            }
            currentIndex--;
            positionMs = 0L;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return; // Only advance position if playing
            }
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                stop(); // No current track, stop playback
                return;
            }
            positionMs = Math.min(positionMs + deltaMs, getDurationMs());
            if (positionMs >= getDurationMs()) {
                stop(); // End of track, stop playback
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp volume between 0 and 100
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
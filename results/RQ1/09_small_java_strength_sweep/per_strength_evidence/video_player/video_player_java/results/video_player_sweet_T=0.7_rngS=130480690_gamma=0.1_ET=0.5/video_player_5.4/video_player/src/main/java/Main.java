
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example demo usage
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Sample Track 1", 4000));
        playlist.add(new MediaTrack("track2", "Sample Track 2", 6000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // 2 seconds of playback
        player.pause();
        player.tick(2000); // Additional 2 seconds of playback will not advance position due to pause
        player.setVolume(60);
        player.mute();
        player.unmute();
        player.seek(3000); // Seek to 3 seconds
        player.next(); // Move to next track
        player.stop();
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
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

        public void add(MediaTrack track) {
            tracks.add(track);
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
                throw new IllegalArgumentException("Delta cannot be negative");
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

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState() == State.PLAYING) {
                return;
            }
            currentState(State.PLAYING);
        }

        public void pause() {
            if (currentState() == State.PAUSED) {
                return;
            }
            currentState(State.PAUSED);
        }

        public void stop() {
            currentState(State.STOPPED);
            currentPosition(0L);
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (isEmptyPlaylist()) {
                return 0L;
            }
            return currentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (isEmptyPlaylist()) {
                return null;
            }
            return currentTrack();
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (isEmptyPlaylist()) {
                return 0L;
            }
            currentPosition(clamp(targetMs, 0L, currentTrack().getDurationMs()));
            return positionMs;
        }

        public boolean next() {
            if (isEmptyPlaylist() || (currentIndex + 1) >= playlist.size()) {
                stop();
                return false;
            }
            currentPosition(0L);
            currentIndex++;
            currentState(State.PLAYING);
            return true;
        }

        public boolean previous() {
            if (isEmptyPlaylist() || (currentIndex - 1) < 0) {
                stop();
                return false;
            }
            currentPosition(0L);
            currentIndex--;
            currentState(State.PLAYING);
            return true;
        }

        public void tick(long deltaMs) {
            if (isEmptyPlaylist() || (currentState() != State.PLAYING)) {
                return;
            }
            currentPosition(clamp(positionMs + deltaMs, 0L, currentTrack().getDurationMs()));
            if (positionMs == currentTrack().getDurationMs()) {
                stop();
            }
        }

        public void setVolume(int v) {
            volume = clamp(v, 0, 100);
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
            return isMuted() ? 0 : getVolume();
        }

        private void currentState(State newState) {
            state = newState;
        }

        private State currentState() {
            return state;
        }

        private void currentPosition(long newPosition) {
            positionMs = newPosition;
        }

        private MediaTrack currentTrack() {
            return playlist.get(currentIndex);
        }

        private boolean isEmptyPlaylist() {
            return playlist.size() == 0;
        }

        private long clamp(long value, long min, long max) {
            if (value < min) {
                return min;
            }
            if (value > max) {
                return max;
            }
            return value;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
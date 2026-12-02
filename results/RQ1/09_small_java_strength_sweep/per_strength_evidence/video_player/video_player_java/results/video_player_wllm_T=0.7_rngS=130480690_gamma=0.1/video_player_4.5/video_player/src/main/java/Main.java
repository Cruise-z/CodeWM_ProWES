
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example demo usage
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new MediaTrack("track2", "Sample Track 2", 4000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // 2 seconds of playback
        player.pause();
        player.tick(1000); // Additional second, but won't progress due to being paused
        player.stop();
    }

    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0); // Ensuring non-negative duration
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

    public static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack track) {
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

    public static class DeterministicClock {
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

    public static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // Default midpoint volume
        private boolean muted = false;

        public Player(Playlist playlist) {
            if (playlist == null || playlist.size() == 0) {
                throw new IllegalArgumentException("Playlist cannot be null or empty");
            }
            this.playlist = playlist;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStateIs(State.STOPPED)) {
                resetPosition();
            }
            changeStateTo(State.PLAYING);
        }

        public void pause() {
            changeStateTo(State.PAUSED);
        }

        public void stop() {
            changeStateTo(State.STOPPED);
            resetPosition();
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long clampedPosition = Math.min(Math.max(targetMs, 0), getDurationMs());
            positionMs = clampedPosition;
            if (currentStateIs(State.PLAYING) && positionMs >= getDurationMs()) {
                stop();
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                stop();
                currentIndex++;
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                stop();
                currentIndex--;
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateIs(State.PLAYING)) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100);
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
            return isMuted() ? 0 : volume;
        }

        private boolean currentStateIs(State targetState) {
            return state == targetState;
        }

        private void changeStateTo(State newState) {
            state = newState;
        }

        private void resetPosition() {
            positionMs = 0L;
        }
    }

    public static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
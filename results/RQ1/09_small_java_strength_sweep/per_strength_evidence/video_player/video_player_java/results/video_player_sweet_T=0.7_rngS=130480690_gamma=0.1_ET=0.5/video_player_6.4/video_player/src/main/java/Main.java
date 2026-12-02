
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example demo usage
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Sample Track 1", 42000)); // 42 seconds
        playlist.add(new MediaTrack("track2", "Sample Track 2", 60000)); // 60 seconds

        Player player = new Player(playlist);
        player.play();
        player.tick(5000); // 5 seconds
        player.seek(60000); // 1 minute
        player.pause();
        player.next();
        player.setVolume(60);
        player.mute();
        player.unmute();
    }

    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0);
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
        private final List<MediaTrack> tracks;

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
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Index out of bounds in Playlist");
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
            nowMs += Math.max(deltaMs, 0);
            return nowMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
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
            if (currentStatePermitsTransition()) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (currentStatePermitsTransition()) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                this.positionMs = 0L;
            } else {
                this.positionMs = Math.min(Math.max(targetMs, 0), currentTrack.getDurationMs());
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                this.positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                this.positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStatePermitsTransition()) {
                this.positionMs += Math.max(deltaMs, 0);
                updateOnTimeExceed();
            }
        }

        public void setVolume(int v) {
            this.volume = Math.min(Math.max(v, 0), 100);
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return isMuted() ? 0 : getVolume();
        }

        private boolean currentStatePermitsTransition() {
            return this.state == State.PLAYING || this.state == State.PAUSED;
        }

        private void updateOnTimeExceed() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null && currentTrack.getDurationMs() <= positionMs) {
                this.positionMs = Math.min(positionMs, currentTrack.getDurationMs());
                this.state = State.STOPPED;
            }
        }
    }

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
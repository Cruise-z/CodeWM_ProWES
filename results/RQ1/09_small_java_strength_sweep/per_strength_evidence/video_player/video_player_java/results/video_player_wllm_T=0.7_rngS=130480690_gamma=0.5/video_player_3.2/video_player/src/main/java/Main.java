import java.util.ArrayList;
import java.util.List;

class Main {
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
                throw new IndexOutOfBoundsException("Invalid track index: " + idx);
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
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0L;
            volume = 100; // Default volume is maximum
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStateValid() && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (currentStateValid() && state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentStateValid()) {
                state = State.STOPPED;
                positionMs = 0L;
            }
        }

        private boolean currentStateValid() {
            return playlist.size() > 0 && currentIndex >= 0 && currentIndex < playlist.size();
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentStateValid() && targetMs >= 0) {
                positionMs = Math.min(targetMs, getDurationMs());
            }
            return positionMs;
        }

        public boolean next() {
            if (currentStateValid() && currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentStateValid() && currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateValid() && state == State.PLAYING && deltaMs >= 0) {
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs == getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v >= 0 && v <= 100) {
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

    public static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    public static void main(String[] args) {
        // Minimal demo wiring
        Playlist pl = new Playlist();
        pl.add(new MediaTrack("t1", "Demo Track 1", 1000));
        pl.add(new MediaTrack("t2", "Demo Track 2", 2000));

        Player player = new Player(pl);

        player.play();
        player.tick(500);
        player.stop();
    }
}
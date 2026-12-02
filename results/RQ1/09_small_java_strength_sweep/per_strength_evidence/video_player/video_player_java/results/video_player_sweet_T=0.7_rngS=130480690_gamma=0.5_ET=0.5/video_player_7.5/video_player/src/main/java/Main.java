import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Runtime bootstrap: minimal demo wiring in main()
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
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 0;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStateHasCurrentTrack()) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (currentStateHasCurrentTrack()) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (!currentStateHasCurrentTrack()) {
                return 0L;
            }
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (!currentStateHasCurrentTrack()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (!currentStateHasCurrentTrack()) {
                return positionMs;
            }
            long maxPosition = Math.max(0L, Math.min(getDurationMs(), targetMs));
            positionMs = maxPosition;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateHasCurrentTrack() && state == State.PLAYING) {
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
            }
            if (v != this.volume) {
                this.volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            if (!muted) {
                this.muted = true;
            }
        }

        public void unmute() {
            if (muted) {
                this.muted = false;
            }
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }

        private boolean currentStateHasCurrentTrack() {
            return currentIndex >= 0 && currentIndex < playlist.size();
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Demonstration wiring
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo", 1000));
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
            this.playlist = pl;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 0;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (size() == 0)	return;
            if (currentState() == State.STOPPED) {
                currentIndex = 0;
                positionMs = 0L;
            }
            state = State.PLAYING;
        }

        public void pause() {
            if (currentState() == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentIndex = -1;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return currentIndex != -1 ? currentTrack().getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentIndex != -1 ? currentTrack() : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentState() == State.STOPPED)	return 0L;
            positionMs = Math.max(0L, Math.min(Math.round(targetMs), getCurrentTrack().getDurationMs()));
            return positionMs;
        }

        public boolean next() {
            if (currentState() == State.STOPPED || currentIndex >= size() - 1)	return false;
            currentIndex++;
            positionMs = 0L;
            state = State.PLAYING;
            return true;
        }

        public boolean previous() {
            if (currentState() == State.STOPPED || currentIndex <= 0)	return false;
            currentIndex--;
            positionMs = 0L;
            state = State.PLAYING;
            return true;
        }

        public void tick(long deltaMs) {
            if (currentState() == State.PLAYING) {
                positionMs = Math.max(0L, Math.min(positionMs + deltaMs, getCurremtTrack().getDurationMs()));
                if (positionMs >= getCurrentTrack().getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100));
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

        private int size() {
            return playlist.size();
        }

        private State currentState() {
            return state;
        }

        private MediaTrack currentTrack() {
            return playlist.get(currentIndex);
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
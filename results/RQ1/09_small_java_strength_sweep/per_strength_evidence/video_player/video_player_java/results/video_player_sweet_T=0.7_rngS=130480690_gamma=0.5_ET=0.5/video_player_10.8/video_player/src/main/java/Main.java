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
            this.currentIndex = Playlist.NO_POSITION;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 0;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (size() == 0) {
                return;
            }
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
            currentIndex = Playlist.NO_POSITION;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (size() == 0 || currentState() == State.STOPPED) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (size() == 0 || currentState() == State.STOPPED) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (size() == 0) {
                return 0L;
            }
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > getDurationMs()) {
                positionMs = getDurationMs();
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (size() == 0 || currentIndex >= size() - 1) {
                stop();
                return false;
            }
            currentIndex++;
            positionMs = 0L;
            return true;
        }

        public boolean previous() {
            if (size() == 0 || currentIndex <= 0) {
                stop();
                return false;
            }
            currentIndex--;
            positionMs = 0L;
            return true;
        }

        public void tick(long deltaMs) {
            if (size() == 0 || currentState() != State.PLAYING) {
                return;
            }
            positionMs += deltaMs;
            if (positionMs >= getDurationMs()) {
                positionMs = getDurationMs();
                stop();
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

        private int size() {
            return playlist.size();
        }

        private State currentState() {
            return state;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
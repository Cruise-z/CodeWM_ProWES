import java.util.ArrayList;
import java.util.List;

enum State {
    STOPPED,
    PLAYING,
    PAUSED
}

class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000);
        playlist.add(track1);
        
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

    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack track) {
            if (track != null) {
                tracks.add(track);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Index: " + idx);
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
                throw new IllegalArgumentException("deltaMs must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // Default volume set to 50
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
            if (!playlist.all().isEmpty() && !state.equals(State.PLAYING)) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state.equals(State.PLAYING)) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            resetPositionAndIndex();
        }

        public long getPositionMs() {
            return state == State.STOPPED ? 0L : positionMs;
        }

        public long getDurationMs() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            throw new IllegalStateException("No tracks available");
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long clampedPosition = Math.min(Math.max(targetMs, 0L), getDurationMs());
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                positionMs = clampedPosition;
            } else {
                throw new IllegalStateException("Cannot seek while stopped or no tracks available");
            }
            if (clampedPosition >= getDurationMs() && !state.equals(State.STOPPED)) {
                state = State.STOPPED;
            }
            resetPositionAndIndex();
            return positionMs;
        }

        public boolean next() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size() - 1) {
                resetPositionAndIndex();
                currentIndex++;
                state = State.STOPPED; // Ensure track starts from stopped state
                play();
                return true;
            }
            resetPositionAndIndex();
            state = State.STOPPED; // Reached end of playlist
            return false;
        }

        public boolean previous() {
            if (!playlist.all().isEmpty() && currentIndex > 0) {
                resetPositionAndIndex();
                currentIndex--;
                state = State.STOPPED; // Ensure track starts from stopped state
                play();
                return true;
            }
            resetPositionAndIndex();
            state = State.STOPPED; // Already at the beginning
            return false;
        }

        public void tick(long deltaMs) {
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                if (!muted) {
                    positionMs += deltaMs;
                    if (positionMs >= getDurationMs() && !state.equals(State.STOPPED)) {
                        positionMs = 0L;
                        next(); // Move to the next track or stay stopped at the last
                    }
                }
            } else {
                throw new IllegalStateException("Cannot tick while stopped or no tracks available");
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
            }
            this.volume = v;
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
            return muted ? 0 : volume;
        }

        private void resetPositionAndIndex() {
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                this.positionMs = 0L;
            } else {
                this.positionMs = 0L;
            }
            this.currentIndex = 0; // Assuming resetting to start of playlist on stop
        }
    }
}
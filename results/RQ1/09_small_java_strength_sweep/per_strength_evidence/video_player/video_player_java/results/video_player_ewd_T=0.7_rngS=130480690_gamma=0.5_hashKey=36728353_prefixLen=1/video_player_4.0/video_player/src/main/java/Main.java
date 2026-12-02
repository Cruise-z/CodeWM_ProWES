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
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // Default volume
        private boolean muted = false;

        public Player(Playlist playlist) {
            this.playlist = playlist;
            if (playlist.size() == 0) {
                this.state = State.STOPPED;
            } else {
                this.state = State.PAUSED; // Ready to play but paused initially
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && !(state.equals(State.PLAYING))) {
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
            resetPosition();
        }

        public long getPositionMs() {
            return positionMs;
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
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long clampedPosition = Math.min(Math.max(targetMs, 0L), getDurationMs());
            if (state != State.STOPPED) {
                this.positionMs = clampedPosition;
            }
            if (clampedPosition >= getDurationMs() && !playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                next();
            }
            return clampedPosition;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                resetPosition();
                currentIndex++;
                state = State.PLAYING;
                return true;
            } else {
                resetPosition();
                state = State.STOPPED;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                resetPosition();
                currentIndex--;
                state = State.PLAYING;
                return true;
            } else {
                resetPosition();
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                if (state.equals(State.PLAYING)) {
                    positionMs += deltaMs;
                    if (positionMs >= getDurationMs()) {
                        positionMs = 0L;
                        if (!next()) {
                            state = State.STOPPED; // Reached the last track and stopped playing.
                        }
                    }
                }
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
            if (muted) {
                return 0;
            } else {
                return volume;
            }
        }

        private void resetPosition() {
            this.positionMs = 0L;
        }
    }
}
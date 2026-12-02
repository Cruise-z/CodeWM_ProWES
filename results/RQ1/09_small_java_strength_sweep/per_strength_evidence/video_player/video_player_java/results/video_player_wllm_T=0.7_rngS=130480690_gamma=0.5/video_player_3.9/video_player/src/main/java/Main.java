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
        private long nowMs = 0L;

        public DeterministicClock() {}

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta time must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static class State {
        private State() {}

        public static final State STOPPED = new State();
        public static final State PLAYING = new State();
        public static final State PAUSED = new State();
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex = -1;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // Default volume is 50
        private boolean muted = false;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStateHasTrack()) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (currentStateHasTrack()) {
                if (state == State.PLAYING) {
                    state = State.PAUSED;
                }
            }
        }

        public void stop() {
            if (currentStateHasTrack()) {
                positionMs = 0L;
                currentIndex = -1;
                state = State.STOPPED;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentStateHasTrack()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentStateHasTrack()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentStateHasTrack()) {
                positionMs = Math.max(0L, Math.min(targetMs, playlist.get(currentIndex).getDurationMs()));
                return positionMs;
            }
            return 0L;
        }

        public boolean next() {
            if (currentStateHasTrack()) {
                currentIndex++;
                if (currentIndex >= playlist.size()) {
                    stop();
                    return false;
                } else {
                    positionMs = 0L;
                    state = State.PLAYING;
                    return true;
                }
            }
            return false;
        }

        public boolean previous() {
            if (currentStateHasTrack()) {
                currentIndex--;
                if (currentIndex < 0) {
                    stop();
                    return false;
                } else {
                    positionMs = 0L;
                    state = State.PLAYING;
                    return true;
                }
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateHasTrack()) {
                if (state == State.PLAYING) {
                    positionMs = Math.max(0L, Math.min(positionMs + deltaMs, playlist.get(currentIndex).getDurationMs()));
                    if (positionMs == getDurationMs()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
            }
            volume = v;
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

        private boolean currentStateHasTrack() {
            return playlist.size() > 0 && currentIndex >= 0 && currentIndex < playlist.size();
        }
    }

    public static void main(String[] args) {
        // Minimal demo wiring
        Playlist pl = new Playlist();
        pl.add(new MediaTrack("t1", "Demo Track 1", 2000));
        pl.add(new MediaTrack("t2", "Demo Track 2", 3000));

        Player player = new Player(pl);

        player.play();
        player.tick(500);
        player.stop();
    }
}
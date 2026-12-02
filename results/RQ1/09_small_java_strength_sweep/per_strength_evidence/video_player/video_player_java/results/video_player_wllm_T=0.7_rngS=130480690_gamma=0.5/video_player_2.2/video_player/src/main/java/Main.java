import java.util.ArrayList;
import java.util.List;

public class Main {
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
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = -1; // No track selected initially
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100; // Default volume is maximum
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0; // Start with the first track if none selected
            }
            if (currentIndex != -1) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1; // No track selected after stopping
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex == -1) {
                return positionMs; // No track to seek
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs >= duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex >= 0 && currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.PLAYING) {
                    state = State.STOPPED; // Stopped at the end of the current track
                }
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.PLAYING) {
                    state = State.STOPPED; // Stopped at the end of the current track
                }
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || currentIndex == -1) {
                return;
            }
            positionMs = Math.min(positionMs + deltaMs, getDurationMs());
            if (positionMs >= getDurationMs()) {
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
    }

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    public static void main(String[] args) {
        Playlist pl = new Playlist();
        pl.add(new MediaTrack("t1", "Demo", 1000));
        Player player = new Player(pl);

        player.play();
        player.tick(500);
        player.stop();
    }
}
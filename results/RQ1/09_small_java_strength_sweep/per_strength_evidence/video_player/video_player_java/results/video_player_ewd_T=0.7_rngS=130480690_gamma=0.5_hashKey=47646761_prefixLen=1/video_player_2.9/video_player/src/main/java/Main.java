
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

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
            if (t == null) {
                throw new IllegalArgumentException("Track cannot be null");
            }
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
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
            this.currentIndex = -1; // Invalid index to represent no track loaded
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < 0 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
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
            currentPositionMs = 0L;
            currentIndex = -1; // Reset to no track loaded
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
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
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            stop(); // If we reached the end, stop playback
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            stop(); // If we are already at the start, stop playback
            return false;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state != State.PLAYING) {
                return; // Only advance position if playing
            }
            long newPositionMs = positionMs + deltaMs;
            if (newPositionMs >= getDurationMs()) {
                positionMs = getDurationMs();
                state = State.STOPPED;
            } else {
                positionMs = newPositionMs;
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

    public static void main(String[] args) {
        // Demo usage of the Player
        Playlist pl = new Playlist();
        MediaTrack t1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack t2 = new MediaTrack("t2", "Demo Track 2", 2000);
        pl.add(t1);
        pl.add(t2);

        Player player = new Player(pl);

        player.play();
        player.tick(500);
        System.out.println("Position after tick(500): " + player.getPositionMs() + "ms");
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());

        player.seek(1500);
        System.out.println("Position after seek(1500): " + player.getPositionMs() + "ms");

        player.pause();
        System.out.println("State after pause: " + player.getState());

        player.tick(500);
        System.out.println("Position after tick(500) paused: " + player.getPositionMs() + "ms");

        player.play();
        System.out.println("State after play: " + player.getState());
        player.tick(600);
        System.out.println("Position after tick(600): " + player.getPositionMs() + "ms");

        player.stop();
        System.out.println("State after stop: " + player.getState());
    }
}
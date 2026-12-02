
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
            currentIndex = -1; // Unset the current index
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
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return -1L; // Seek failed due to no valid track loaded
            }
            long clampedTarget = Math.min(Math.max(targetMs, 0L), getDurationMs());
            positionMs = clampedTarget;
            if (clampedTarget == getDurationMs()) {
                state = State.STOPPED;
                positionMs = 0L;
                currentIndex = -1; // Unset the current index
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
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1; // Unset the current index
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1; // Unset the current index
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || currentIndex < 0 || currentIndex >= playlist.size()) {
                return;
            }
            long newPosition = positionMs + deltaMs;
            if (newPosition >= getDurationMs()) {
                positionMs = getDurationMs();
                state = State.STOPPED;
                positionMs = 0L;
                currentIndex = -1; // Unset the current index
            } else {
                positionMs = newPosition;
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100);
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
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 6000);
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(2000);
        System.out.println("Current Position after 2000ms: " + player.getPositionMs() + "ms");
        System.out.println("Current Track Duration: " + player.getDurationMs() + "ms");
        System.out.println("Current Track Index: " + player.getCurrentIndex());

        player.seek(4000);
        System.out.println("Current Position after seeking to 4000ms: " + player.getPositionMs() + "ms");

        player.next();
        System.out.println("Current Track Index after next(): " + player.getCurrentIndex());
        System.out.println("Current Position after switching to next track: " + player.getPositionMs() + "ms");

        player.setVolume(75);
        System.out.println("Volume set to: " + player.getVolume());
        System.out.println("Effective Volume: " + player.getEffectiveVolume());

        player.mute();
        System.out.println("Is Muted after muting?: " + player.isMuted());
        System.out.println("Effective Volume after muting: " + player.getEffectiveVolume());
    }
}
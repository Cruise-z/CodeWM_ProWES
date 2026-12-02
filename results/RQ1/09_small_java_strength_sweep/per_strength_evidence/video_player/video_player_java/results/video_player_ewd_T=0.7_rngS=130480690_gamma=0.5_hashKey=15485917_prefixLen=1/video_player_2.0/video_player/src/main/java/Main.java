import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstrate Player functionality with a simple playlist
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 3000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(1500);  // Advance 1500ms into the first track

        System.out.println("Current position: " + player.getPositionMs());  // Should print 1500
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());  // Should print "Demo Track 1"

        player.next();
        System.out.println("After next:");
        System.out.println("Current position: " + player.getPositionMs());  // Should print 0
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());  // Should print "Demo Track 2"

        player.seek(1000);
        System.out.println("After seeking to 1000ms:");
        System.out.println("Current position: " + player.getPositionMs());  // Should print 1000

        player.pause();
        System.out.println("After pausing:");
        System.out.println("Player state: " + player.getState());  // Should print "PAUSED"

        player.resume();
        System.out.println("After resuming:");
        System.out.println("Player state: " + player.getState());  // Should print "PLAYING"

        player.stop();
        System.out.println("After stopping:");
        System.out.println("Player state: " + player.getState());  // Should print "STOPPED"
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

        public void advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void resume() {
            if (state == State.PAUSED) {
                state = State.PLAYING;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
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
                targetMs = 0L;
            }
            long maxPosition = getDurationMs();
            if (targetMs > maxPosition) {
                targetMs = maxPosition;
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = getDurationMs();
                    state = State.STOPPED;
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            }
            if (v > 100) {
                v = 100;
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
    }

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
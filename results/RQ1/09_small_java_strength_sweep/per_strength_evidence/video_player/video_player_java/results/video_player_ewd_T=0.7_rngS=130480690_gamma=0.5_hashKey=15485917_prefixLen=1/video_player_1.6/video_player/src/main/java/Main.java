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
        player.tick(1500);  // Halfway through track 1
        System.out.println("Current position after tick(1500): " + player.getPositionMs());
        
        player.next();  // Move to track 2
        player.tick(1000);  // First second of track 2
        System.out.println("Current position after next() and tick(1000): " + player.getPositionMs());

        player.seek(2000);  // Seek to the middle of track 2
        System.out.println("Current position after seek(2000): " + player.getPositionMs());

        player.pause();
        System.out.println("Player state after pause(): " + player.getState());

        player.stop();
        System.out.println("Player state after stop(): " + player.getState());

        // Volume control
        player.setVolume(75);
        System.out.println("Volume after setVolume(75): " + player.getVolume());
        
        player.mute();
        System.out.println("Effective volume after mute(): " + player.getEffectiveVolume());
        
        player.unmute();
        System.out.println("Effective volume after unmute(): " + player.getEffectiveVolume());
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
            tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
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
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null || pl.size() == 0) {
                throw new IllegalArgumentException("Playlist must not be null or empty");
            }
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.PAUSED || state == State.STOPPED) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (state != State.STOPPED) {
                state = State.STOPPED;
                positionMs = 0L;
                currentIndex = 0;
            }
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
                targetMs = 0;
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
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
}
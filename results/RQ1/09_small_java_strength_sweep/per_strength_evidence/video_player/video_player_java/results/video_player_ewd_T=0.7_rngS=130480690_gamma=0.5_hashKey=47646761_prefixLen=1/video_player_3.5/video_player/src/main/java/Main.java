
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
        private final ArrayList<MediaTrack> trackList = new ArrayList<>();

        public Playlist() {
            this.tracks = trackList;
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track must not be null");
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
        private final State STOPPED = State.STOPPED;
        private final State PLAYING = State.PLAYING;
        private final State PAUSED = State.PAUSED;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist must not be null");
            }
            this.playlist = pl;
            this.currentIndex = -1;  // -1 indicates no track selected
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex != -1) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            state = State.PAUSED;
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1;  // Deselect the track after stopping
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1 || currentIndex >= playlist.size()) {
                return 0L;
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            return currentTrack.getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1 || currentIndex >= playlist.size()) {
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
            long maxPositionMs = getDurationMs();
            if (maxPositionMs != 0 && targetMs > maxPositionMs) {
                targetMs = maxPositionMs;
            }
            if (targetMs != positionMs && (state == STOPPED || state == PAUSED)) {
                positionMs = targetMs;
            }
            if (targetMs == getDurationMs()) {
                stop();  // Automatically stop at the end of the track
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                return false;
            }
            currentIndex++;
            state = State.PAUSED;
            positionMs = 0L;
            return true;
        }

        public boolean previous() {
            if (currentIndex == -1 || currentIndex <= 0) {
                return false;
            }
            currentIndex--;
            state = State.PAUSED;
            positionMs = 0L;
            return true;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs < 0) {
                return;
            }
            long newPositionMs = positionMs + deltaMs;
            long maxPositionMs = getDurationMs();

            if (newPositionMs >= maxPositionMs) {
                positionMs = maxPositionMs;
                stop();  // Automatically stop at the end of the track
            } else {
                positionMs = newPositionMs;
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
            if (isMuted()) {
                return 0;
            }
            return volume;
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 5000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());
        System.out.println("State: " + player.getState());
        System.out.println("Position: " + player.getPositionMs());

        DeterministicClock clock = new DeterministicClock();
        clock.advance(1000);
        player.tick(1000);
        System.out.println("Position after tick(1000): " + player.getPositionMs());

        clock.advance(4000);
        player.tick(4000);
        System.out.println("Position after tick(4000): " + player.getPositionMs());

        clock.advance(1000);
        player.tick(1000);
        System.out.println("State after tick(1000): " + player.getState());  // Should be stopped

        player.seek(2000);
        System.out.println("Position after seek(2000): " + player.getPositionMs());

        player.pause();
        System.out.println("State after pause: " + player.getState());

        clock.advance(1000);
        player.tick(1000);
        System.out.println("Position after tick(1000) paused: " + player.getPositionMs());

        player.play();
        System.out.println("State after play: " + player.getState());
    }
}
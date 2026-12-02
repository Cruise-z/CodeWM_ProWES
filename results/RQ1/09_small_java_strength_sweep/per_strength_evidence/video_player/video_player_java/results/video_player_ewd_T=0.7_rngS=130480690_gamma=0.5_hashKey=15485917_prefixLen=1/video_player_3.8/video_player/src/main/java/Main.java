import java.util.ArrayList;
import java.util.List;

public class Main {
    public static class MediaTrack {
        private String id;
        private String title;
        private long durationMs;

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
        private List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= size()) {
                throw new IndexOutOfBoundsException();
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
            nowMs = 0L;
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

    public static class Player {
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            playlist = pl;
            currentIndex = -1;
            state = State.STOPPED;
            positionMs = 0L;
            volume = 50;
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && currentIndex == -1) {
                currentIndex = 0;
                positionMs = 0L;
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
            if (currentIndex != -1) {
                currentIndex = -1;
                positionMs = 0L;
                state = State.STOPPED;
            }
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
                return 0L;
            }
            if (targetMs < 0) {
                targetMs = 0L;
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
            }
            positionMs = targetMs;
            if (targetMs == getDurationMs()) {
                stop();
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                stop();
                return false;
            }
            currentIndex++;
            positionMs = 0L;
            if (state == State.PAUSED) {
                play();
            }
            return true;
        }

        public boolean previous() {
            if (currentIndex == -1 || currentIndex == 0) {
                stop();
                return false;
            }
            currentIndex--;
            positionMs = 0L;
            if (state == State.PAUSED) {
                play();
            }
            return true;
        }

        public void tick(long deltaMs) {
            if (currentIndex == -1 || state != State.PLAYING) {
                return;
            }
            positionMs += deltaMs;
            if (positionMs >= getDurationMs()) {
                next();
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
            if (muted) {
                return 0;
            }
            return volume;
        }
    }

    public static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Sample", 1500);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        System.out.println("Player position after tick: " + player.getPositionMs()); // Expected: 500
        player.stop();
    }
}
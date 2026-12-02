import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack t1 = new MediaTrack("t1", "Demo 1", 1000);
        MediaTrack t2 = new MediaTrack("t2", "Demo 2", 1500);

        Playlist playlist = new Playlist();
        playlist.add(t1);
        playlist.add(t2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        System.out.println(player.getState()); // Expected: PLAYING
        System.out.println(player.getPositionMs()); // Expected: 500
        System.out.println(player.getDurationMs()); // Expected: 1000

        player.tick(600);
        System.out.println(player.getState()); // Expected: STOPPED
        System.out.println(player.getPositionMs()); // Expected: 1000

        player.seek(750);
        System.out.println(player.getState()); // Expected: STOPPED
        System.out.println(player.getPositionMs()); // Expected: 750

        player.next();
        System.out.println(player.getState()); // Expected: PAUSED
        System.out.println(player.getCurrentIndex()); // Expected: 1
        System.out.println(player.getDurationMs()); // Expected: 1500

        player.setVolume(75);
        System.out.println(player.getVolume()); // Expected: 75
        System.out.println(player.getEffectiveVolume()); // Expected: 75

        player.mute();
        System.out.println(player.isMuted()); // Expected: true
        System.out.println(player.getEffectiveVolume()); // Expected: 0

        player.unmute();
        System.out.println(player.isMuted()); // Expected: false
        System.out.println(player.getEffectiveVolume()); // Expected: 75

        player.pause();
        System.out.println(player.getState()); // Expected: PAUSED

        player.stop();
        System.out.println(player.getState()); // Expected: STOPPED
    }

    static class MediaTrack {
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

    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track must be non-null");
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
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist must be non-null");
            }
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0 && (state == State.PAUSED || state == State.STOPPED)) {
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
            if (playlist.size() > 0) {
                MediaTrack currentTrack = getCurrentTrack();
                positionMs = Math.min(currentTrack.getDurationMs(), Math.max(positionMs, 0L));
                state = State.STOPPED;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() == 0) {
                return 0L;
            }
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (playlist.size() == 0) {
                return 0L;
            }
            MediaTrack currentTrack = getCurrentTrack();
            long clampedTarget = Math.min(currentTrack.getDurationMs(), Math.max(targetMs, 0L));
            if (clampedTarget == currentTrack.getDurationMs()) {
                state = State.STOPPED;
            } else if (clampedTarget != positionMs) {
                state = State.PAUSED;
            }
            positionMs = clampedTarget;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                positionMs = 0L;
                state = State.PAUSED;
                currentIndex++;
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                positionMs = 0L;
                state = State.PAUSED;
                currentIndex--;
                return true;
            }
            stop();
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                if (newPosition >= getDurationMs()) {
                    positionMs = getDurationMs();
                    state = State.STOPPED;
                } else {
                    positionMs = newPosition;
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(100, Math.max(v, 0));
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
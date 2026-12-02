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
        System.out.println("Current track position: " + player.getPositionMs() + "ms");
        player.tick(600);
        System.out.println("Current track position: " + player.getPositionMs() + "ms");
        System.out.println("Current state: " + player.getState());
        player.pause();
        System.out.println("Current state after pause: " + player.getState());
        player.tick(100);
        System.out.println("Current track position after pause: " + player.getPositionMs() + "ms");
        player.play();
        System.out.println("Current state after resume: " + player.getState());
        player.seek(500);
        System.out.println("Current track position after seek: " + player.getPositionMs() + "ms");
        player.next();
        System.out.println("Current track after next: " + player.getCurrentTrack().getTitle());
        player.previous();
        System.out.println("Current track after previous: " + player.getCurrentTrack().getTitle());
        player.setVolume(75);
        System.out.println("Current volume: " + player.getVolume());
        player.mute();
        System.out.println("Is muted: " + player.isMuted());
        System.out.println("Effective volume when muted: " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Is muted after unmute: " + player.isMuted());
        System.out.println("Effective volume after unmute: " + player.getEffectiveVolume());
        player.stop();
        System.out.println("Current state after stop: " + player.getState());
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
                throw new IllegalArgumentException("Track must not be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of range");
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
                throw new IllegalArgumentException("Delta time must be non-negative");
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
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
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
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs < 0) {
                return;
            }
            positionMs += deltaMs;
            if (positionMs >= getDurationMs()) {
                positionMs = getDurationMs();
                state = State.STOPPED;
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
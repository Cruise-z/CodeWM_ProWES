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
        System.out.println(player.getState()); // Expected: State.PLAYING
        System.out.println(player.getDurationMs()); // Expected: 1000
        System.out.println(player.getPositionMs()); // Expected: 500

        player.tick(600);
        System.out.println(player.getState()); // Expected: State.STOPPED
        System.out.println(player.getDurationMs()); // Expected: 1000
        System.out.println(player.getPositionMs()); // Expected: 1000

        player.next();
        System.out.println(player.getTitleOfCurrentTrack()); // Expected: Demo 2
        System.out.println(player.getDurationMs()); // Expected: 1500

        player.seek(750);
        System.out.println(player.getState()); // Expected: State.PAUSED
        System.out.println(player.getDurationMs()); // Expected: 1500
        System.out.println(player.getPositionMs()); // Expected: 750

        player.setVolume(75);
        System.out.println(player.getVolume()); // Expected: 75
        System.out.println(player.isMuted()); // Expected: false
        System.out.println(player.getEffectiveVolume()); // Expected: 75

        player.mute();
        System.out.println(player.isMuted()); // Expected: true
        System.out.println(player.getEffectiveVolume()); // Expected: 0

        player.unmute();
        System.out.println(player.isMuted()); // Expected: false
        System.out.println(player.getEffectiveVolume()); // Expected: 75

        System.out.println(player.getCurrentIndex()); // Expected: 1
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure duration is non-negative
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
            if (t != null) {
                tracks.add(t);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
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
            nowMs += Math.max(0, deltaMs); // Ensure delta is non-negative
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
            if (state == State.PLAYING || state == State.PAUSED) {
                state = State.STOPPED;
                positionMs = 0L;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentIndex >= 0 && currentIndex < playlist.size() ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                positionMs = Math.min(currentTrack.getDurationMs(), Math.max(0, targetMs));
                state = State.PAUSED;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0L;
                state = State.PAUSED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.PAUSED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                MediaTrack currentTrack = getCurrentTrack();
                if (currentTrack != null && positionMs >= currentTrack.getDurationMs()) {
                    positionMs = currentTrack.getDurationMs();
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(100, Math.max(0, v)); // Clamp volume between 0 and 100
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

        public String getTitleOfCurrentTrack() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getTitle() : "";
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
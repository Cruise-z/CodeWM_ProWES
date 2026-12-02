import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack track1 = new MediaTrack("1", "Track 1", 5000);
        MediaTrack track2 = new MediaTrack("2", "Track 2", 7000);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(3000); // Advance 3 seconds
        System.out.println(player.getCurrentPositionMs()); // Should print 3000
        System.out.println(player.getCurrentState()); // Should print PLAYING

        player.pause();
        System.out.println(player.getCurrentState()); // Should print PAUSED

        player.seek(2500); // Seek within bounds
        System.out.println(player.getCurrentPositionMs()); // Should print 2500

        player.stop();
        System.out.println(player.getCurrentState()); // Should print STOPPED

        System.out.println(player.next()); // Should print true
        System.out.println(player.getCurrentTitle()); // Should print Track 2
        System.out.println(player.getCurrentPositionMs()); // Should print 0

        player.setVolume(50); // Volume control
        System.out.println(player.getVolume()); // Should print 50

        player.mute();
        System.out.println(player.isMuted()); // Should print true
        System.out.println(player.getEffectiveVolume()); // Should print 0

        player.unmute();
        System.out.println(player.isMuted()); // Should print false
        System.out.println(player.getEffectiveVolume()); // Should print 50
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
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

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long currentPositionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.currentPositionMs = 0;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                if (state == State.PAUSED) {
                    state = State.PLAYING;
                } else if (state == State.STOPPED) {
                    state = State.PLAYING;
                    currentPositionMs = 0;
                }
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentPositionMs = 0;
            currentIndex = 0;
        }

        public long getCurrentPositionMs() {
            return currentPositionMs;
        }

        public long getTrackDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                currentPositionMs += deltaMs;
                if (currentPositionMs >= getTrackDurationMs()) {
                    stop();
                }
            }
        }

        public long seek(long targetMs) {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                currentPositionMs = Math.min(Math.max(0, targetMs), getTrackDurationMs());
            }
            return currentPositionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                currentPositionMs = 0;
                if (state == State.PLAYING) {
                    play();
                }
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                currentPositionMs = 0;
                if (state == State.PLAYING) {
                    play();
                }
                return true;
            }
            stop();
            return false;
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(0, v), 100);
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

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public String getCurrentTitle() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getTitle() : "";
        }

        public long getTrackDuration(int index) {
            if (index >= 0 && index < playlist.size()) {
                return playlist.get(index).getDurationMs();
            }
            return 0;
        }
    }
}
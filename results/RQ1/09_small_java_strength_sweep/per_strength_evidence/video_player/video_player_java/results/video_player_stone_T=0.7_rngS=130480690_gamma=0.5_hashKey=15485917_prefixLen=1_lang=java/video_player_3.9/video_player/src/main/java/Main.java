import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstrate the usage of the Player class
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 3000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        System.out.println("Player state: " + player.getState()); // Expected: STOPPED
        System.out.println("Playing...");
        player.play();
        System.out.println("Player state: " + player.getState()); // Expected: PLAYING

        System.out.println("Advancing 500ms...");
        player.tick(500);
        System.out.println("Current position: " + player.getPositionMs()); // Expected: 500

        System.out.println("Pausing...");
        player.pause();
        System.out.println("Player state: " + player.getState()); // Expected: PAUSED

        System.out.println("Stopping...");
        player.stop();
        System.out.println("Player state: " + player.getState()); // Expected: STOPPED
        System.out.println("Returning cleanly.");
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
            this.nowMs = 0L;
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
            this.volume = 100;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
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
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                state = State.STOPPED;
                positionMs = 0L;
                currentIndex = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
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

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0;
            } else if (targetMs > getDurationMs()) {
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
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            } else if (v > 100) {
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
            return isMuted() ? 0 : volume;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
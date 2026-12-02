
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo 1", 1500));
        playlist.add(new MediaTrack("t2", "Demo 2", 2000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demonstrate usage of player
        player.play();
        player.tick(500);
        player.seek(1500);
        player.next();
        player.setVolume(60);
        player.mute();

        // Print some status
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());
        System.out.println("Player position: " + player.getPositionMs() + "ms");
        System.out.println("Player volume: " + player.getEffectiveVolume());
        System.out.println("Player state: " + player.getState());
    }

    // Data structures and interfaces implementation

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensuring non-negative duration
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
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack t) {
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
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += Math.max(0, deltaMs); // Ensuring non-negative delta
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 100;
        private boolean muted = false;

        public Player(Playlist pl) {
            this.playlist = pl;
            if (pl.size() == 0) {
                this.state = State.STOPPED;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0 || state == State.PLAYING) return;
            state = State.PLAYING;
        }

        public void pause() {
            if (state != State.PLAYING) return;
            state = State.PAUSED;
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() == 0 || positionMs < 0 || positionMs > playlist.get(currentIndex).getDurationMs()) {
                return 0;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0 || positionMs < 0 || positionMs > playlist.get(currentIndex).getDurationMs()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentStateIsInvalidForAction()) {
                return positionMs;
            }
            positionMs = Math.min(Math.max(0, targetMs), getDurationMs());
            return positionMs;
        }

        public boolean next() {
            if (currentStateIsInvalidForAction()) {
                return false;
            }
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
            } else {
                stop();
                return false;
            }
            positionMs = 0;
            return true;
        }

        public boolean previous() {
            if (currentStateIsInvalidForAction()) {
                return false;
            }
            if (currentIndex > 0) {
                currentIndex--;
            } else {
                stop();
                return false;
            }
            positionMs = 0;
            return true;
        }

        public void tick(long deltaMs) {
            if (currentStateIsInvalidForAction()) {
                return;
            }
            positionMs += Math.max(0, deltaMs); // Ensuring non-negative delta
            if (positionMs >= getDurationMs()) {
                stop();
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(0, v), 100); // Ensuring volume in [0..100]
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

        private boolean currentStateIsInvalidForAction() {
            return playlist.size() == 0 || (state != State.PLAYING && state != State.PAUSED);
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
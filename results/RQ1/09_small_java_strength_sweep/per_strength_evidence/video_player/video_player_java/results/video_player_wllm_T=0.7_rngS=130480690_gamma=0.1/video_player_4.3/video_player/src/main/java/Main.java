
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

    // Enum representing the state of the Player
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Class representing a media track
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0); // Ensure duration is non-negative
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

    // Class representing a playlist of media tracks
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

    // Class providing a controlled, deterministic clock
    static class DeterministicClock {
        private long nowMs = 0;

        public DeterministicClock() {}

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Class representing a media player
    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 50; // Default volume in [0..100]
        private boolean muted = false;

        public Player(Playlist pl) {
            this.playlist = pl;
            if (pl.size() > 0) {
                this.currentIndex = 0;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state != State.PAUSED) {
                state = State.PAUSED;
            }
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
            if (currentState() == null) {
                return 0;
            }
            return currentState().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            return currentState();
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentState() == null) {
                return positionMs;
            }
            long clampedPosition = Math.max(0, Math.min(targetMs, currentState().getDurationMs()));
            positionMs = clampedPosition;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || currentState() == null) {
                return;
            }
            positionMs = Math.min(positionMs + deltaMs, currentState().getDurationMs());
            if (positionMs >= currentState().getDurationMs()) {
                stop();
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp volume in [0..100]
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

        private MediaTrack currentState() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }
    }
}
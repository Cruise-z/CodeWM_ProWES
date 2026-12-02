
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Play the playlist
        player.play();

        // Simulate time passing with ticks
        player.tick(500);
        System.out.println("Position after 500ms: " + player.getPositionMs());

        // Seek within the track
        player.seek(750);
        System.out.println("Position after seeking to 750ms: " + player.getPositionMs());

        // Move to the next track
        player.next();
        System.out.println("Current track after moving to next: " + player.getCurrentTrack().getTitle());

        // Pause the player
        player.pause();
        System.out.println("Player state after pausing: " + player.getState());

        // Resume playing
        player.play();
        System.out.println("Player state after resuming: " + player.getState());

        // Stop the player
        player.stop();
        System.out.println("Player state after stopping: " + player.getState());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (id == null || id.isEmpty()) {
                throw new IllegalArgumentException("ID cannot be null or empty");
            }
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null");
            }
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
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track cannot be null");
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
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
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                return; // Cannot play an empty playlist
            }
            if (state != State.PLAYING) {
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
            if (playlist.size() == 0 || currentIndex >= playlist.size()) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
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
            if (state != State.PLAYING) {
                return; // Only advance position if playing
            }
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            long newPosition = positionMs + deltaMs;
            long duration = getDurationMs();
            if (newPosition >= duration) {
                stop(); // End of track, stop playback
            } else {
                positionMs = newPosition;
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
            }
            this.volume = v;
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
}
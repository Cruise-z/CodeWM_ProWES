import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks to the playlist
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 1500));
        
        // Create a player with the playlist
        Player player = new Player(playlist);
        
        // Play the player
        player.play();
        
        // Advance the player by 500ms
        player.tick(500);
        
        // Stop the player
        player.stop();
        
        // Return cleanly
        return;
    }

    // Domain Entity: Media metadata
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

    // Domain Entity: Playlist model
    static class Playlist {
        private List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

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
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Pure Rule: Deterministic clock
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

    // Enum for player state
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Pure Rule: Player state machine
    static class Player {
        private Playlist playlist;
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
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (this.state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() > 0) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() > 0) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0L;
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
            }
            if (this.state == State.PLAYING) {
                this.positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                this.stop();
                this.currentIndex++;
                this.play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                this.stop();
                this.currentIndex--;
                this.play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (this.state == State.PLAYING) {
                this.positionMs = seek(this.positionMs + deltaMs);
                if (this.positionMs == getDurationMs()) {
                    this.stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            }
            if (v > 100) {
                v = 100;
            }
            this.volume = v;
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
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
}
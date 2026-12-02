import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks to playlist
        playlist.add(new MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 5000));
        
        // Create player with playlist
        Player player = new Player(playlist);
        
        // Play the player
        player.play();
        
        // Simulate time passage
        player.tick(1000); // 1 second passes
        
        // Pause the player
        player.pause();
        
        // Unpause the player
        player.play();
        
        // Simulate time passage
        player.tick(1500); // Another 1.5 seconds passes
        
        // Stop the player
        player.stop();
        
        // Return cleanly
    }

    // Media track class
    static class MediaTrack {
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

    // Playlist class
    static class Playlist {
        private List<MediaTrack> tracks;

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
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Deterministic clock class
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

    // Player state enum
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Player class
    static class Player {
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist must not be null");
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
            if (state != State.PLAYING) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            if (state != State.STOPPED) {
                this.state = State.STOPPED;
                this.positionMs = 0L;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0;
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
            }
            this.positionMs = targetMs;
            if (state == State.PLAYING) {
                this.state = State.STOPPED;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                this.positionMs = 0L;
                this.state = State.STOPPED;
                this.currentIndex++;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                this.positionMs = 0L;
                this.state = State.STOPPED;
                this.currentIndex--;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                this.positionMs += deltaMs;
                if (this.positionMs >= getDurationMs()) {
                    this.positionMs = getDurationMs();
                    this.state = State.STOPPED;
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                this.volume = 0;
            } else if (v > 100) {
                this.volume = 100;
            } else {
                this.volume = v;
            }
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
            if (muted) {
                return 0;
            }
            return volume;
        }
    }
}
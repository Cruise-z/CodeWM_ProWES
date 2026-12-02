import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks to playlist
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));
        
        // Create player with playlist
        Player player = new Player(playlist);
        
        // Play the player
        player.play();
        
        // Simulate time passage
        player.tick(500);
        player.tick(1000);
        player.tick(1000); // This should move to the next track
        
        // Pause the player
        player.pause();
        
        // Unpause the player
        player.play();
        
        // Seek within current track
        player.seek(1000);
        player.tick(1000); // This should move to the next track again
        
        // Go to the previous track
        player.previous();
        
        // Increase volume
        player.setVolume(50);
        player.increaseVolume(10);
        
        // Mute and unmute
        player.mute();
        player.unmute();
        
        // Get some information from the player
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());
        System.out.println("Player position: " + player.getPositionMs());
        System.out.println("Player volume: " + player.getVolume());
        System.out.println("Player state: " + player.getState());
    }

    // Enum for player state
    enum State {
        STOPPED,
        PLAYING,
        PAUSED;
    }

    // Class representing a media track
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

    // Class representing a playlist of media tracks
    static class Playlist {
        private final List<MediaTrack> tracks;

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

    // Class representing a clock that can be advanced manually
    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            nowMs = 0L;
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

    // Player state machine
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
            playlist = pl;
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0L;
            volume = 50; // Default volume
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            state = State.PAUSED;
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = Math.max(currentIndex - 1, 0);
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < playlist.size() && playlist.get(currentIndex) != null) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < playlist.size() && playlist.get(currentIndex) != null) {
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
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                return true;
            }
            state = State.STOPPED;
            currentIndex = Math.max(currentIndex - 1, 0);
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                return true;
            }
            state = State.STOPPED;
            currentIndex = 0;
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs = seek(positionMs + deltaMs);
                if (positionMs >= getDurationMs()) {
                    next(); // Automatically move to the next track
                }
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

        public void increaseVolume(int increment) {
            setVolume(volume + increment);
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
            if (muted) {
                return 0;
            }
            return volume;
        }
    }
}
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
        
        // Advance the player position by 500ms
        player.tick(500);
        
        // Stop the player
        player.stop();
        
        // Return cleanly
    }

    // Domain Entity: Media metadata
    static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }
    }

    // Domain Entity: Playlist model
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
                throw new IndexOutOfBoundsException("Index out of bounds");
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

    // Enum for Player state
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Pure Rule: Player state machine and tick-driven progression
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
            this.volume = 50; // Default volume
            this.muted = false;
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
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = 0; // Reset track position when stopped
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.durationMs : 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // Out of bounds, return null
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return positionMs; // Cannot seek without a current track
            }
            if (targetMs < 0) {
                targetMs = 0; // Clamp to 0
            }
            if (targetMs > currentTrack.durationMs) {
                targetMs = currentTrack.durationMs; // Clamp to duration
            }
            positionMs = targetMs;
            if (state == State.PLAYING) {
                play(); // Ensure it continues playing after seeking
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0; // Reset position when moving to the next track
                play(); // Automatically play the next track
                return true;
            }
            state = State.STOPPED; // Reached end of playlist, stop playing
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0; // Reset position when moving to the previous track
                play(); // Automatically play the previous track
                return true;
            }
            state = State.STOPPED; // At the beginning, stop playing
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs < 0) {
                return; // Only progress when playing and deltaMs is non-negative
            }
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return; // Cannot progress without a current track
            }
            if (positionMs + deltaMs >= currentTrack.durationMs) {
                seek(currentTrack.durationMs); // End of track, clamp to duration and stop
                stop();
            } else {
                seek(positionMs + deltaMs); // Progress forward
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                volume = 0; // Clamp to 0
            } else if (v > 100) {
                volume = 100; // Clamp to 100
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
}
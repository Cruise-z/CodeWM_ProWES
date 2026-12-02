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
            if (currentTrack == null) {
                return 0L;
            }
            return currentTrack.durationMs;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // No track available
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return positionMs; // Cannot seek without an active track
            }
            if (targetMs < 0) {
                targetMs = 0; // Clamp to 0ms
            }
            if (targetMs > currentTrack.durationMs) {
                targetMs = currentTrack.durationMs; // Clamp to end of track
            }
            positionMs = targetMs;
            if (state == State.PLAYING) {
                advanceTime(targetMs - positionMs); // Update playback time
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentPositionToZero();
                currentIndex++;
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentPositionToZero();
                currentIndex--;
                return true;
            }
            currentPositionToZero();
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                advanceTime(deltaMs);
                handleEndOfTrack();
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0; // Minimum volume
            }
            if (v > 100) {
                v = 100; // Maximum volume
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
            if (muted) {
                return 0; // Muted results in 0 effective volume
            }
            return volume;
        }

        // Helper Methods

        // Advance the playback position by deltaMs.
        // Stops playback if the end of the track is reached.
        private void advanceTime(long deltaMs) {
            if (state == State.PLAYING) {
                MediaTrack currentTrack = getCurrentTrack();
                if (currentTrack != null) {
                    long newPositionMs = positionMs + deltaMs;
                    if (newPositionMs <= currentTrack.durationMs) {
                        positionMs = newPositionMs;
                    } else {
                        positionMs = currentTrack.durationMs;
                        // Automatically stop at the end of the track
                        stop();
                    }
                }
            }
        }

        // Handle logic at the end of a track
        // Moves to the next track or stops playback
        private void handleEndOfTrack() {
            if (state == State.STOPPED) {
                return; // Already stopped
            }
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null && positionMs == currentTrack.durationMs) {
                currentPositionToZero();
                if (!next()) {
                    stop();
                }
            }
        }

        // Resets the current position to zero while maintaining other states
        private void currentPositionToZero() {
            if (state != State.STOPPED) {
                positionMs = 0; // Reset the current position
            }
        }
    }
}
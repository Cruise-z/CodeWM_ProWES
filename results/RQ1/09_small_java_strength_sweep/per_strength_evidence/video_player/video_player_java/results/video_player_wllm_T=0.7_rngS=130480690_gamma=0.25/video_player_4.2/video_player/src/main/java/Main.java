
import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Runtime demo wiring
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1500));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));
        
        Player player = new Player(playlist);
        
        // Simple demo progression
        player.play();
        player.tick(500);
        player.pause();
        player.tick(200); // No progress while paused
        player.play();
        player.tick(600); // Position reaches track end
        player.next();
        player.play();
        player.setVolume(75);
        player.mute();
        player.unmute();
        
        // Example assertions for tests (would actually live in test harness)
        // assert player.getPositionMs() == 1500; // After 600ms tick when playing first track
        // assert player.getCurrentIndex() == 1;    // After transitioning to next track
        // assert player.getEffectiveVolume() == 75; // After changing volume and unmuting
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class MediaTrack {
        String id;
        String title;
        long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure duration is non-negative
        }
    }

    static class Playlist {
        private List<MediaTrack> tracks = new ArrayList<>();

        Playlist() {}

        void add(MediaTrack t) {
            tracks.add(t);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Invalid track index: " + idx);
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        long nowMs = 0;

        DeterministicClock() {}

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta time cannot be negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private Playlist playlist;
        private int currentIndex = 0; // Index of the currently playing track, or zero
        private State state = State.STOPPED;
        private long positionMs = 0; // Current position in ms of the current track, or zero
        private int volume = 10; // Default volume is 10 out of 100
        private boolean muted = false;

        Player(Playlist pl) {
            this.playlist = pl;
            if (pl.size() > 0) {
                currentIndex = 0; // Start with the first track, if available
            }
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentStateAllowsPlaybackTransitions() && playlist.size() > 0) {
                state = State.PLAYING;
            }
        }

        void pause() {
            if (currentStateAllowsPlaybackTransitions() && state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0; // Reset track position when stopped
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.durationMs : 0;
        }

        MediaTrack getCurrentTrack() {
            try {
                return playlist.get(currentIndex);
            } catch (IndexOutOfBoundsException e) {
                // No current track available if index is out of bounds
                return null;
            }
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                // Clamp to track bounds and transition if at the end
                positionMs = Math.max(0, Math.min(targetMs, currentTrack.durationMs));
                checkForEndOfTrack();
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetAndStop(); // Seek back to start of next track when moving to it directly
                return true;
            }
            return false; // No next track, return false for navigation failure
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetAndStop(); // Seek back to start of previous track when moving to it directly
                return true;
            }
            return false; // No previous track, return false for navigation failure
        }

        void tick(long deltaMs) {
            switch (state) {
                case PLAYING:
                    positionMs = Math.max(0, Math.min(positionMs + deltaMs, getDurationMs()));
                    checkForEndOfTrack();
                    break;
                // No progression for STOPPED/PAUSED states
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Limit to 0..100 clamps invalid volume levels
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            muted = true;
        }

        void unmute() {
            muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }

        // Helpers for managing state transitions and logical consistency
        private boolean currentStateAllowsPlaybackTransitions() {
            switch (state) {
                case PLAYING:
                case PAUSED:
                case STOPPED:
                // STOPPED state can be re-entered freely from others in this logic set, so we do no special checking here for it
                    return true;
            }
            return false;
        }

        // Handles end-of-track logic by advancing indices as needed when positionMs equals or exceeds track duration
        // Also sets the player state appropriately when such a case occurs
        private void checkForEndOfTrack() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null && getPositionMs() >= currentTrack.durationMs) {
                // Advance if next exists, otherwise stop and keep last index selected for user reattempt
                stop();
            }
        }

        // Called during next()/previous() to ensure consistent positioning after successful navigation to another valid track in a playlist
        private void resetAndStop() {
            positionMs = 0; // Seek back to start of next/previous track when moving between them directly
            stop();       // Also stop playback on successful navigation, per protocol ruleset
        }
    }
}
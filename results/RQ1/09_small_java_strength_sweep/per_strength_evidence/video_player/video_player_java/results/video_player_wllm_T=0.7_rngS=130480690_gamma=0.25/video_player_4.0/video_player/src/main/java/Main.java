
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
        private int volume = 100;    // Current volume level [0..100]
        private boolean muted = false;// Is playback muted
        private DeterministicClock clock = new DeterministicClock();

        Player(Playlist pl) {
            this.playlist = pl;
            if (!playlist.all().isEmpty()) {
                currentIndex = 0; // Start at the first track, or zero
            }
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentStateIsPlayable() && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        void pause() {
            if (currentStateIsPlayable() && state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            positionMs = 0; // Reset position when stopping
            currentStateResetToStopped();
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
                return null;
            }
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                positionMs = Math.max(0, Math.min(targetMs, currentTrack.durationMs));
            }
            currentStateResetToStoppedIfAtEndOfTrack();
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetAndReportSuccessfulNavigation();
            } else if (currentIndex >= playlist.size() - 1) {
                // Wraparound case if next was called on last element
                currentIndex = 0; // Wraparound to beginning if we want, or stay on last element
            }
            currentStateResetToStoppedIfAtEndOfTrack();
            return currentIndex <= playlist.size() - 1;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetAndReportSuccessfulNavigation();
            }
            currentStateResetToStoppedIfAtEndOfTrack();
            return currentIndex <= 0;
        }

        void tick(long deltaMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null && state == State.PLAYING) {
                positionMs = Math.max(0, Math.min(positionMs + deltaMs, currentTrack.durationMs));
                currentStateResetToStoppedIfAtEndOfTrack();
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v)); // Clamp to 0..100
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
            return muted ? 0 : volume;
        }

        // Helpers for managing state transitions, etc.
        private boolean currentStateIsPlayable() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null && currentTrack.durationMs >= positionMs;
        }

        private void currentStateResetToStopped() {
            positionMs = 0; // Always reset position when stopping
            state = State.STOPPED;
            mute();       // Also mute when stopped (consistent behavior)
        }

        private void currentStateResetToStoppedIfAtEndOfTrack() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null && currentTrack.durationMs <= positionMs) {
                stop(); // If end of the track, go into stopped state
            }
        }

        private void resetAndReportSuccessfulNavigation() {
            positionMs = 0;    // Always reset position when moving to a different track
            currentStateResetToStopped(); // Always report STOPPED state upon navigation completion
        }
    }
}
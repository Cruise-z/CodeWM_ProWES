import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Bootstrap demo player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 6000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // Advance 2 seconds
        player.play();
        player.tick(2500); // Advance 2.5 seconds more, past track 1's duration
        player.next();       // Move to track 2
        player.play();
        player.mute();
        player.setVolume(75);
        player.seek(2000);   // Seek to 2 seconds
        player.next();       // Reached end of playlist, should stay on last track, set state to STOPPED
        player.previous();   // Back to track 1
        player.stop();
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
            if (t != null) {
                tracks.add(t);
            }
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null; // Index out of bounds
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs = 0;

        DeterministicClock() {}

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
            if (deltaMs >= 0) {
                nowMs += deltaMs;
            }
            return nowMs;
        }
    }

    static class Player {
        static enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }

        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume 50%
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentState().getDurationMs() > 0 || nextState().getDurationMs() > 0) {
                this.state = State.PLAYING;
            }
        }

        void pause() {
            if (currentState().getDurationMs() > 0 || nextState().getDurationMs() > 0) {
                this.state = State.PAUSED;
            }
        }

        void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.currentIndex = 0;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack track = currentState();
            return track != null ? track.durationMs : 0;
        }

        MediaTrack getCurrentTrack() {
            return currentState();
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            MediaTrack track = currentState();
            if (track != null) {
                this.positionMs = Math.max(0, Math.min(targetMs, track.durationMs));
            }
            return this.positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                this.positionMs = 0;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                this.positionMs = 0;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                this.positionMs = Math.min(positionMs + deltaMs, currentState().durationMs);
                if (getPositionMs() == currentState().durationMs) {
                    // Reached the end of the current track, try to play the next track
                    if (!next()) {
                        stop(); // No more tracks, stop playback
                    } else {
                        play(); // Play the next track
                    }
                }
            }
        }

        void setVolume(int v) {
            this.volume = Math.max(0, Math.min(v, 100)); // Clamp volume between 0 and 100
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            this.muted = true;
        }

        void unmute() {
            this.muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return muted ? 0 : volume;
        }

        private MediaTrack currentState() {
            return playlist.get(currentIndex);
        }

        private MediaTrack nextState() {
            return playlist.get(currentIndex + 1);
        }
    }
}
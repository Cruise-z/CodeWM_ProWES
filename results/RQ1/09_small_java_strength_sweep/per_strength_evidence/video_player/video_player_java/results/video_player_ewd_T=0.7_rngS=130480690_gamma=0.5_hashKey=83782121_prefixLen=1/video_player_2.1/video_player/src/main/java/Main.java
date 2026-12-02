import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demo play functionality
        player.play();
        player.tick(2500); // Advance 2.5 seconds
        System.out.println("Position after 2.5s: " + player.getPositionMs());
        player.pause();
        System.out.println("State after pause: " + player.getState());
        player.seek(1000); // Seek to 1 second
        System.out.println("Position after seek to 1s: " + player.getPositionMs());
        player.stop();
        System.out.println("State after stop: " + player.getState());
        player.next(); // Move to next track
        System.out.println("Current track after next(): " + player.getCurrentTrack().getTitle());
        player.setVolume(50);
        System.out.println("Volume set to: " + player.getVolume());
        player.mute();
        System.out.println("Is muted: " + player.isMuted());
        System.out.println("Effective volume after mute: " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Is muted after unmute: " + player.isMuted());
        System.out.println("Effective volume after unmute: " + player.getEffectiveVolume());

        // Return cleanly
    }

    // Media metadata entity
    static class MediaTrack {
        final String id;
        final String title;
        final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }
    }

    // Playlist model
    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        Playlist() {}

        void add(MediaTrack t) {
            tracks.add(t);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " out of bounds for size " + tracks.size());
            }
            return tracks.get(idx);
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // DeterministicClock
    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            nowMs = 0;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Player state machine
    static class Player {
        final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist pl) {
            playlist = pl;
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0;
            volume = 50; // Default volume is 50%
            muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex >= playlist.size()) {
                return; // No tracks to play
            }
            state = State.PLAYING;
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= playlist.size()) {
                return 0;
            }
            return playlist.get(currentIndex).durationMs;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            if (currentIndex >= playlist.size()) {
                return positionMs; // No current track to seek
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state != State.PLAYING) {
                return; // Do nothing if not playing
            }
            if (currentIndex >= playlist.size()) {
                return; // No current track to progress
            }
            long duration = getDurationMs();
            positionMs += deltaMs;
            if (positionMs >= duration) {
                positionMs = duration;
                state = State.STOPPED; // Auto-stop at end of track
            }
        }

        void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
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
    }

    // Enum for Player states
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
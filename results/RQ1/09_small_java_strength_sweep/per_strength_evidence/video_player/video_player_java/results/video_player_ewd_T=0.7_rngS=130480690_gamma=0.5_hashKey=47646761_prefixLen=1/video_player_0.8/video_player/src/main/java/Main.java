import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create a playlist and add tracks
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("2", "Demo Track 2", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demonstrate player functionality
        player.play();
        player.tick(2000); // Simulate 2 seconds of playback
        player.pause();
        player.tick(1000); // Simulate another second of playback while paused (should not progress)
        player.play();
        player.tick(4000); // Simulate 4 more seconds of playback (should reach end of track)
        player.next(); // Move to the next track
        player.seek(3000); // Seek to 3 seconds into the next track
        player.setVolume(50);
        player.mute();
        player.unmute();
        player.stop();
    }

    // Media metadata entity
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0); // Ensure duration is non-negative
        }

        String getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        long getDurationMs() {
            return durationMs;
        }
    }

    // Playlist model
    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

        void add(MediaTrack track) {
            tracks.add(track);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null; // Return null for invalid indices
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks); // Return a copy of the tracks list
        }
    }

    // Deterministic clock utilities
    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            this.nowMs = 0;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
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

        Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (state == State.PAUSED || state == State.STOPPED) {
                state = State.PLAYING;
            }
        }

        void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0;
            currentIndex = 0;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                long duration = currentTrack.getDurationMs();
                positionMs = Math.min(Math.max(targetMs, 0), duration);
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
            if (state == State.PLAYING) {
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs == getDurationMs()) {
                    stop();
                }
            }
        }

        void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100); // Clamp volume between 0 and 100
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

    // Enum for player states
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
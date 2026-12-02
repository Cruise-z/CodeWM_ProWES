import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo usage of the Player with a sample Playlist and MediaTracks
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "First Track", 3000);
        MediaTrack track2 = new MediaTrack("2", "Second Track", 4000);
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(2500); // Play for 2500 milliseconds
        player.next(); // Move to the next track
        player.tick(2000); // Play for 2000 milliseconds
        player.stop(); // Stop the player
    }

    static class MediaTrack {
        final String id;
        final String title;
        final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure duration is non-negative
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        Playlist() {}

        void add(MediaTrack track) {
            if (track != null) {
                tracks.add(track);
            }
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs = 0L;

        DeterministicClock() {}

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0L;
        }

        long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // Default volume level
        private boolean muted = false;

        Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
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
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.durationMs : 0L;
        }

        MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(targetMs, duration));
            return positionMs;
        }

        boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    state = State.STOPPED;
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp volume between 0 and 100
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

        enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }
    }
}
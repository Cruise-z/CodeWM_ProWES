import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000L);
        MediaTrack track2 = new MediaTrack("t2", "Second Track", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500L); // Play for 500ms
        player.stop();

        player.next(); // Move to the next track
        player.play();
        player.tick(1500L); // Play for 1500ms which should cover the track duration

        player.previous(); // Move back to the previous track
        player.setVolume(75); // Set volume to 75
        player.mute(); // Mute the player
        player.unmute(); // Unmute the player
        player.seek(200L); // Seek to 200ms

        player.resetPosition(); // Reset position to the start of the track
        player.stop(); // Stop the player
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id != null ? id : "";
            this.title = title != null ? title : "";
            this.durationMs = durationMs >= 0 ? durationMs : 0L;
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

    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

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
            throw new IndexOutOfBoundsException("Track index out of bounds");
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            this.nowMs = 0L;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0L;
        }

        long advance(long deltaMs) {
            if (deltaMs > 0L) {
                nowMs += deltaMs;
            }
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist != null ? playlist : new Playlist();
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100;
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex >= playlist.size()) {
                currentIndex = 0;
            }
            state = State.PLAYING;
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            resetPosition();
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long clampLower = 0L;
            long clampUpper = getDurationMs();
            positionMs = Math.max(Math.min(targetMs, clampUpper), clampLower);
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetPosition();
                play();
                return true;
            } else {
                resetPosition();
                stop();
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetPosition();
                play();
                return true;
            } else {
                resetPosition();
                play();
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(getPositionMs() + deltaMs);
                if (newPosition == getDurationMs()) {
                    pause();
                    positionMs = newPosition;
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(Math.min(v, 100), 0);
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

        void resetPosition() {
            positionMs = 0L;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
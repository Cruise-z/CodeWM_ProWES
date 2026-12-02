
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example demo usage
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new MediaTrack("track2", "Sample Track 2", 4000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // 2 seconds of playback
        player.pause();
        player.tick(1000); // Additional second, but won't progress due to being paused
        player.setVolume(75);
        player.mute();
        player.unmute();
        player.seek(6000); // Seek beyond track duration should clamp to track end
        player.next(); // Move to the next track
        player.previous(); // Move back to the previous track
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs);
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

    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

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
                throw new IllegalArgumentException("Delta must be non-negative: " + deltaMs);
            }
            nowMs += deltaMs;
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

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0 || positionMs >= getCurrentTrack().getDurationMs()) {
                stop();
                return;
            }
            state = State.PLAYING;
        }

        public void pause() {
            state = State.PAUSED;
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0 || currentIndex < 0 || currentIndex >= playlist.size()) {
                throw new IllegalStateException("No track available");
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            targetMs = Math.min(Math.max(targetMs, 0L), getCurrentTrack().getDurationMs());
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                stop();
                currentIndex++;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                stop();
                currentIndex--;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs < 0) {
                return;
            }
            positionMs = Math.min(positionMs + deltaMs, getCurrentTrack().getDurationMs());
            if (positionMs >= getCurrentTrack().getDurationMs()) {
                stop();
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100);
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
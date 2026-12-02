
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
            if (currentStateValid() && state == State.PAUSED) {
                state = State.PLAYING;
            } else if (currentStateValid() && state == State.STOPPED) {
                state = State.PLAYING;
                positionMs = 0L;
            }
        }

        public void pause() {
            if (currentStateValid() && state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentStateValid() && (state == State.PLAYING || state == State.PAUSED)) {
                state = State.STOPPED;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentStateValid() ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentStateValid() ? currentIndex : -1;
        }

        public long seek(long targetMs) {
            if (currentStateValid() && state != State.STOPPED) {
                positionMs = Math.max(0, Math.min(targetMs, getDurationMs()));
            }
            return positionMs;
        }

        public boolean next() {
            if (currentStateValid() && currentIndex < playlist.size() - 1) {
                stop();
                currentIndex++;
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentStateValid() && currentIndex > 0) {
                stop();
                currentIndex--;
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateValid() && state == State.PLAYING) {
                positionMs += Math.max(0, deltaMs);
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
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

        private boolean currentStateValid() {
            return playlist.size() > 0 && currentIndex >= 0 && currentIndex < playlist.size();
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
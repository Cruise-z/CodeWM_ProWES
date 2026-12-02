import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo usage of Player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Track One", 3000));
        playlist.add(new MediaTrack("track2", "Track Two", 2500));

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs >= 0 ? durationMs : 0;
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
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            if (track != null) {
                this.tracks.add(track);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            this.nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs >= 0) {
                this.nowMs += deltaMs;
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

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.STOPPED && playlist.size() > 0) {
                state = State.PLAYING;
            } else if (state == State.PAUSED) {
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
            positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = targetMs < 0 ? 0 : Math.min(targetMs, duration);
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop(); // Reset position and set STOPPED
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop(); // Reset position and set STOPPED
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = getDurationMs(); // Clamp to end of track
                    state = State.STOPPED;
                }
            }
        }

        public void setVolume(int v) {
            volume = v < 0 ? 0 : Math.min(v, 100);
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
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
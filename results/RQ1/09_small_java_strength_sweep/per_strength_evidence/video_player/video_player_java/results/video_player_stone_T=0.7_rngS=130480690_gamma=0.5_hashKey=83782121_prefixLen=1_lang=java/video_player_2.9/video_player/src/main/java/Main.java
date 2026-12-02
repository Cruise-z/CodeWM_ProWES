import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstration of basic player functionality
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 1000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 1500);
        
        playlist.add(track1);
        playlist.add(track2);
        
        Player player = new Player(playlist);
        
        player.play();
        player.tick(500); // Should advance to 500ms in the first track
        player.next();    // Moves to the second track and resets position to 0
        player.seek(1200); // Seeks to 1200ms in the second track
        player.pause();   // Pauses the player
        player.stop();    // Stops the player
    }

    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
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

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for size " + tracks.size());
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                return; // No tracks to play
            }
            if (state == State.PAUSED || state == State.STOPPED) {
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
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() == 0) {
                return 0;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (playlist.size() == 0) {
                return 0;
            }
            long duration = getDurationMs();
            positionMs = Math.max(0, Math.min(targetMs, duration));
            return positionMs;
        }

        public boolean next() {
            if (playlist.size() == 0 || currentIndex >= playlist.size() - 1) {
                stop();
                return false;
            }
            currentIndex++;
            positionMs = 0;
            state = State.STOPPED;
            return true;
        }

        public boolean previous() {
            if (playlist.size() == 0 || currentIndex <= 0) {
                stop();
                return false;
            }
            currentIndex--;
            positionMs = 0;
            state = State.STOPPED;
            return true;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || playlist.size() == 0) {
                return;
            }
            long duration = getDurationMs();
            positionMs += deltaMs;
            if (positionMs >= duration) {
                if (!next()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100));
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

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
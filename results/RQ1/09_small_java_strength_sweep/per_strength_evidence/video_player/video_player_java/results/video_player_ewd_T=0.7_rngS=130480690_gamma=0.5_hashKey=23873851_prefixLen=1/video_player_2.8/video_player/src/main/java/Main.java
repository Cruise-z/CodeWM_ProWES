import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo usage of the player
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo", 1000));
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

    static class Playlist {
        private final List<MediaTrack> tracks;
        private final int maxSize;

        public Playlist() {
            this(100); // Default maximum size of 100 tracks
        }

        public Playlist(int maxSize) {
            this.tracks = new ArrayList<>();
            this.maxSize = maxSize;
        }

        public void add(MediaTrack t) {
            if (tracks.size() < maxSize) {
                tracks.add(t);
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
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class Player {
        private final Playlist playlist;
        private final DeterministicClock clock;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.clock = new DeterministicClock();
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.STOPPED && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex != -1) {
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
            currentIndex = -1;
            positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex != -1) {
                long duration = getDurationMs();
                positionMs = Math.min(Math.max(0, targetMs), duration);
                return positionMs;
            }
            return 0;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                stop(); // Reset position and state
                currentIndex++;
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                stop(); // Reset position and state
                currentIndex--;
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    stop(); // End of track
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(0, v), 100);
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
}
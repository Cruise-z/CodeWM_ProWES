import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack track1 = new MediaTrack("t1", "Demo 1", 1000L);
        MediaTrack track2 = new MediaTrack("t2", "Demo 2", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500L); // 500ms into the first track
        player.tick(600L); // 1100ms, end of the first track, auto-stop
        player.next();
        player.tick(1000L); // 1s into the second track
        player.stop();

        assert player.getState() == Player.State.STOPPED;
        assert player.getCurrentIndex() == 1;
        assert player.getPositionMs() == 1000L;
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("durationMs must be non-negative");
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

    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Track index out of bounds");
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
                throw new IllegalArgumentException("Delta must be non-negative");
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

        public enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return; // no tracks to play
            }
            if (state == State.PAUSED) {
                state = State.PLAYING;
            } else {
                resetTrack();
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
            resetTrack();
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0L;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0L;
            }
            long maxPosition = getDurationMs();
            if (targetMs > maxPosition) {
                targetMs = maxPosition;
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetTrack();
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetTrack();
                return true;
            }
            stop();
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return;
            }
            long newPosition = seek(positionMs + deltaMs);
            if (newPosition >= getDurationMs()) {
                next();
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            } else if (v > 100) {
                v = 100;
            }
            volume = v;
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
            return isMuted() ? 0 : volume;
        }

        private void resetTrack() {
            state = State.STOPPED;
            positionMs = 0L;
        }
    }
}
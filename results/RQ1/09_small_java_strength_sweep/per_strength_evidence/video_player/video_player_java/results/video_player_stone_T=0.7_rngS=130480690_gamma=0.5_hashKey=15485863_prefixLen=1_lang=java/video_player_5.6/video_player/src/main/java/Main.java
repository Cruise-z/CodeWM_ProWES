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

        player.next();
        player.tick(1500L); // Play for 1500ms, reaching the end
        player.tick(1L);   // Attempting further play, player should be stopped

        player.previous();
        player.tick(500L); // Play for 500ms
        player.setVolume(110); // Attempt setting volume out of bound
        player.mute();
        player.tick(500L); // Play while muted
        player.unmute();
        player.tick(500L); // Play after un-muting
        player.seek(550L);   // Seek within the track
        player.tick(550L);   // Play for another 550ms
        player.stop();     // End of demonstration
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(final String id, final String title, final long durationMs) {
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
            nowMs += deltaMs;
            return now();
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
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
            this.volume = 50;  // default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                throw new IllegalStateException("Current index points to an invalid track");
            }
            if (state == State.PAUSED) {
                setState(State.PLAYING);
            } else {
                setState(State.PLAYING);
                this.positionMs = 0L;  // reset to start of track
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                setState(State.PAUSED);
            }
        }

        public void stop() {
            setState(State.STOPPED);
            this.positionMs = 0L;  // reset to start of track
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
                throw new IllegalStateException("Current index points to an invalid track");
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long clampMin = 0L;
            long clampMax = playlist.get(currentIndex).getDurationMs();
            positionMs = Math.max(Math.min(clampMax, targetMs), clampMin);

            if (targetMs >= playlist.get(currentIndex).getDurationMs() && state != State.PAUSED) {
                setState(State.STOPPED);
            }

            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                setState(State.STOPPED);
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                setState(State.STOPPED);
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(getPositionMs() + deltaMs);
                if (newPosition >= playlist.get(currentIndex).getDurationMs()) {
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(Math.min(100, v), 0);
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

        private void setState(State state) {
            this.state = state;
        }
    }
}
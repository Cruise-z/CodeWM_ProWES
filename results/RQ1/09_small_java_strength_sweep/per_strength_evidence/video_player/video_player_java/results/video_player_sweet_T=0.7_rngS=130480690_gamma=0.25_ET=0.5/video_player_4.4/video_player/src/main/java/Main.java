import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Bootstrap demo player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 4000));
        playlist.add(new MediaTrack("t3", "Demo Track 3", 5000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // Advance 2 seconds
        player.next();       // Move to next track
        player.play();
        player.tick(3500); // Advance 3.5 seconds
        player.previous();   // Move back to previous track
        player.play();
        player.tick(5000); // Advance 5 seconds
        player.stop();
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure non-negative duration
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

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Invalid track index: " + idx);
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
            nowMs += Math.max(0, deltaMs); // Advance forward, cannot go backward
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

        public Player(Playlist pl) {
            this.playlist = pl;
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
            if (currentState().equals(State.STOPPED)) {
                currentIndex = 0; // Always start from beginning if stopped
            }
            changeState(State.PLAYING);
        }

        public void pause() {
            changeState(State.PAUSED);
        }

        public void stop() {
            changeState(State.STOPPED);
            positionMs = 0L;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            try {
                return playlist.get(currentIndex);
            } catch (IndexOutOfBoundsException e) {
                return null; // No current track when playlist is empty
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return positionMs = 0L;
            }
            positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetAndStop();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetAndStop();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentState().equals(State.PLAYING)) {
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs >= getDurationMs()) {
                    // Reached the end of the track, simulate auto stop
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
            return isMuted() ? 0 : volume;
        }

        private void changeState(State newState) {
            switch (newState) {
                case PLAYING:
                    positionMs = Math.max(0, Math.min(positionMs, getDurationMs())); // Clamp position if needed
                    break;
                case PAUSED:
                case STOPPED:
                    positionMs = Math.max(0, Math.min(positionMs, getDurationMs())); // Clamp position if needed
                    break;
            }
            state = newState;
        }

        private State currentState() {
            return state;
        }

        private void resetAndStop() {
            positionMs = 0L;
            changeState(State.STOPPED);
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
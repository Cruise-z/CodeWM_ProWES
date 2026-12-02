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
        player.tick(2000); // Advance 2 seconds
        player.previous();   // Move back to previous track
        player.seek(2500);   // Seek to 2.5 seconds
        player.mute();       // Mute the player
        player.setVolume(75); // Set volume to 75
        player.unmute();     // Unmute the player
        player.stop();       // Stop the player
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0); // Ensure non-negative duration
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
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Invalid track index: " + idx);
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
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += Math.max(deltaMs, 0); // Advance forward, clamping negative delta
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
            this.positionMs = 0;
            this.volume = 50; // Default volume is 50
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState().equals(State.STOPPED)) {
                resetPositionAndIndex();
            }
            changeState(State.PLAYING);
        }

        public void pause() {
            changeState(State.PAUSED);
        }

        public void stop() {
            changeState(State.STOPPED);
            resetPositionAndIndex();
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            return playlist.size() > 0 ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                resetPositionAndIndex();
                return positionMs;
            }
            positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetPositionAndIndex();
                return true;
            }
            changeState(State.STOPPED);
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetPositionAndIndex();
                return true;
            }
            changeState(State.STOPPED);
            return false;
        }

        public void tick(long deltaMs) {
            if (currentState().equals(State.PLAYING)) {
                positionMs = Math.max(positionMs, 0);
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs >= getDurationMs()) {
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
                    // Additional state transition logic can be added here if required
                    break;
                case PAUSED:
                    // Additional state transition logic can be added here if required
                    break;
                case STOPPED:
                    // Additional state transition logic can be added here if required
                    break;
            }
            state = newState;
        }

        private State currentState() {
            return state;
        }

        private void resetPositionAndIndex() {
            positionMs = 0;
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null || currentState().equals(State.STOPPED)) {
                currentIndex = 0;
            }
        }
    }
}
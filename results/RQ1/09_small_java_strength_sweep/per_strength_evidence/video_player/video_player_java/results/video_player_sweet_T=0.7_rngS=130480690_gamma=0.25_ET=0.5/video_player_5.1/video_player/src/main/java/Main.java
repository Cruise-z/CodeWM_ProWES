import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Bootstrap demo player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 6000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // Advance 2 seconds
        player.play();
        player.tick(2500); // Advance 2.5 seconds more, past track 1's duration
        player.next();       // Move to track 2
        player.play();
        player.tick(6000); // Advance 6 seconds
        player.previous();   // Back to track 1
        player.play();
        player.mute();
        player.setVolume(70); // Volume should remain zero while muted
        player.unmute();
        player.setVolume(70); // Volume should now be 70
        player.stop();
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
            return idx >= 0 && idx < tracks.size() ? tracks.get(idx) : null;
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0; // Initialization with 0 indicates a reset state
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += Math.max(deltaMs, 0); // Advance forward, clamping non-negative deltas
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
            this.volume = 100; // Default max volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState().size() == 0 || currentState().get(currentIndex) == null) {
                this.state = State.STOPPED;
            } else if (this.state != State.PLAYING) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (this.state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = currentState().get(currentIndex);
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            return currentState().get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = currentState().get(currentIndex);
            if (currentTrack != null) {
                this.positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            }
            return this.positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < currentState().size()) {
                currentIndex++;
                this.positionMs = 0;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                this.positionMs = 0;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (this.state == State.PLAYING) {
                this.positionMs = Math.max(0, this.positionMs + deltaMs);
                MediaTrack currentTrack = currentState().get(currentIndex);
                if (currentTrack != null && this.positionMs >= currentTrack.getDurationMs()) {
                    // Reached the end of the current track, set state to STOPPED
                    this.positionMs = this.currentState().get(this.currentIndex).getDurationMs();
                    this.pause();
                    this.stop();
                }
            }
        }

        public void setVolume(int v) {
            this.volume = Math.max(0, Math.min(v, 100));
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
            return this.muted ? 0 : this.volume;
        }

        private List<MediaTrack> currentState() {
            return playlist.all();
        }
    }
}
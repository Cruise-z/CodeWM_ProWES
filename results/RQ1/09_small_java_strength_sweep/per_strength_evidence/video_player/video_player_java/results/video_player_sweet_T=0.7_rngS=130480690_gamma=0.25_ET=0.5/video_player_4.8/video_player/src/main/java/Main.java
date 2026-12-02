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
        player.tick(6000); // Advance 6 seconds
        player.previous();   // Move back to previous track
        player.play();
        player.seek(2500);   // Seek to 2.5 seconds
        player.mute();       // Mute player
        player.setVolume(75); // Set volume to 75
        player.unmute();     // Unmute player
        player.stop();       // Stop player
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
            nowMs += Math.max(0, deltaMs); // Advance forward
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
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState().equals(State.PAUSED)) {
                // If player paused, continue from where it stopped
                this.state = State.PLAYING;
            } else if (currentState().equals(State.STOPPED)) {
                // If player stopped, check for non-empty playlist before play
                if (!playlist.all().isEmpty()) {
                    this.positionMs = 0; // Reset position at the start of the track
                    this.state = State.PLAYING;
                }
            }
        }

        public void pause() {
            if (currentState().equals(State.PLAYING)) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.positionMs = 0; // Reset position when stopped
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
                return null;
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                this.positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            }
            return this.positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                this.positionMs = 0; // Reset position when moving to next track
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                this.positionMs = 0; // Reset position when moving to previous track
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentState().equals(State.PLAYING)) {
                this.positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (getPositionMs() == getDurationMs()) {
                    // If end of the track, pause or switch to next track based on implementation need
                    // This simple implementation will just pause
                    // this.pause();
                    // Implementing auto skip to next track:
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            this.volume = Math.max(0, Math.min(v, 100)); // Volume between 0 and 100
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

        private State currentState() {
            return this.state;
        }
    }
}
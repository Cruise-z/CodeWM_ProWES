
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
        player.next();       // Move to next track, which is track2
        player.previous();   // Move back to track1
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure non-negative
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
            if (track != null) {
                tracks.add(track);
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
        private long nowMs = 0;

        public DeterministicClock() {}

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                deltaMs = 0; // Prevent advancing into the past
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 50; // Default midpoint volume
        private boolean muted = false;

        public Player(Playlist pl) {
            if (pl == null || pl.size() == 0) {
                throw new IllegalArgumentException("Playlist must contain at least one track");
            }
            this.playlist = pl;
            currentState(State.STOPPED);
        }

        private void setCurrentState(State newState) {
            if (newState == null) {
                throw new IllegalArgumentException("State cannot be null");
            }
            this.state = newState;
            if (newState == State.STOPPED) {
                this.positionMs = 0;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState(State.PLAYING)) {
                // Implementing additional logic if needed
            }
        }

        public void pause() {
            currentState(State.PAUSED);
        }

        public void stop() {
            currentState(State.STOPPED);
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = playlist.get(currentIndex);
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            targetMs = Math.max(0, Math.min(targetMs, duration)); // Clamp to track bounds
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop(); // Reset and stop when moving to the next track
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop(); // Reset and stop when moving to the previous track
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentState.getState() == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                long duration = getDurationMs();
                if (newPosition >= duration) {
                    currentState(State.STOPPED);
                    positionMs = duration; // End of track, clamped to track duration
                } else {
                    positionMs = newPosition;
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp to [0..100]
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
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
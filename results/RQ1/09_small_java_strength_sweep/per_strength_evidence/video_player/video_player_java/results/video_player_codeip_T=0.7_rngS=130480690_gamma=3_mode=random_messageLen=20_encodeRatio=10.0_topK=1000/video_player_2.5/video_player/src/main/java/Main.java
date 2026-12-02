import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entrypoint: minimal demo wiring in main(); no IO; returns cleanly
    public static void main(String[] args) {
        // Create a playlist and add media tracks
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Play the player, advance time, then stop
        player.play();
        player.tick(500);
        player.stop();

        // Additional checks can be done here as needed
    }

    // Media metadata entity: MediaTrack(id, title, durationMs>=0)
    static class MediaTrack {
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

    // Playlist model: ordered list of MediaTrack; simple accessors; Player holds current index
    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track must not be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // DeterministicClock: explicit, test-controlled time progression utilities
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

    // Player state machine: STOPPED/PLAYING/PAUSED transitions; tick-driven progression; seek clamping; end-of-track stop
    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist must not be null");
            }
            this.playlist = pl;
            this.currentIndex = -1; // No track selected initially
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < 0) {
                if (playlist.size() > 0) {
                    currentIndex = 0;
                    positionMs = 0L;
                } else {
                    throw new IllegalStateException("Cannot play an empty playlist");
                }
            }
            state = State.PLAYING;
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentIndex = -1; // Reset track selection
            positionMs = 0L; // Reset position
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0) {
                return 0L;
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            return currentTrack.getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex < 0) {
                throw new IllegalStateException("No track selected");
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            long clampedPosition = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            positionMs = clampedPosition;
            if (clampedPosition >= currentTrack.getDurationMs() && state == State.PLAYING) {
                stop();
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < 0) {
                return false;
            }
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED; // Automatically stop when moving to the next track
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex < 0) {
                return false;
            }
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED; // Automatically stop when moving to the previous track
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return;
            }
            if (currentIndex < 0) {
                return;
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            long newPosition = positionMs + deltaMs;
            if (newPosition >= currentTrack.getDurationMs()) {
                positionMs = currentTrack.getDurationMs();
                stop();
            } else {
                positionMs = newPosition;
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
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
            return muted ? 0 : volume;
        }
    }

    // Enum for player state transitions
    enum State {
        STOPPED,
        PLAYING,
        PAUSED;
    }
}
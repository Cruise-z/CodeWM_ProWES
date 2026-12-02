import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        MediaTrack track3 = new MediaTrack("t3", "Demo Track 3", 3000L);

        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        // Create a player
        Player player = new Player(playlist);
        
        // Demonstrate player functionality
        player.play();
        player.tick(500L); // Advance 500ms
        player.tick(600L); // Advance another 600ms, reaching end of track 1
        player.tick(100L); // Advance 100ms, track 2 starts
        player.tick(1800L); // Advance to the end of track 2
        player.tick(500L); // Advance past the end, track 3 starts
        player.tick(2999L); // Advance nearly to the end of track 3
        player.tick(2L);   // Advance to the end of track 3, player stops automatically
        
        player.previous(); // Go to track 2
        player.previous(); // Go to track 1
        player.previous(); // Stay at track 1, can't go previous further
        
        player.next();     // Go to track 2
        player.next();     // Go to track 3
        player.next();     // Stay at track 3, can't go next further

        player.stop();     // Stop playing

        player.setVolume(50);
        player.mute();
        player.unmute();
        
        player.seek(1500L); // Seek to middle of track 2
        player.seek(-1L);   // Seek to start of track 2, clamped
        player.seek(4000L); // Seek to end of track 3, clamped

        player.stop();     // End demo
    }

    // Enum for Player states
    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Class representing a single media track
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

    // Class representing a list of media tracks
    public static class Playlist {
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

    // Class providing a controlled, deterministic clock
    public static class DeterministicClock {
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

    // Class representing a player for media tracks
    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= playlist.size()) {
                return; // Can't play if there's no tracks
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
            positionMs = 0L;
            currentIndex = 0;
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
            } else if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.STOPPED) {
                    state = State.PAUSED; // Move to paused if previously stopped
                }
                return true;
            }
            stop(); // End of playlist, stop player
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.STOPPED) {
                    state = State.PAUSED; // Move to paused if previously stopped
                }
                return true;
            }
            stop(); // Start of playlist, stop player
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return; // Ignore ticks when not playing
            }
            long newPosition = seek(positionMs + deltaMs);
            if (newPosition >= getDurationMs()) {
                next();
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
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
}
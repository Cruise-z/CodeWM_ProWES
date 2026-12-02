import java.util.ArrayList;
import java.util.List;

public class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demo play functionality
        player.play();
        player.tick(2500); // Advance 2.5 seconds
        System.out.println("Position after 2.5s: " + player.getPositionMs());
        player.pause();
        System.out.println("State after pause: " + player.getState());
        player.seek(1000); // Seek to 1 second
        System.out.println("Position after seek to 1s: " + player.getPositionMs());
        player.stop();
        System.out.println("State after stop: " + player.getState());
        player.next(); // Move to next track
        System.out.println("Current track after next(): " + player.getCurrentTrack().getTitle());
        player.setVolume(50);
        System.out.println("Volume set to: " + player.getVolume());
        player.mute();
        System.out.println("Is muted after mute(): " + player.isMuted());
        System.out.println("Effective volume after mute(): " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Is muted after unmute(): " + player.isMuted());
        System.out.println("Effective volume after unmute(): " + player.getEffectiveVolume());
    }

    // Media metadata entity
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

    // Playlist model: ordered list of MediaTrack
    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track cannot be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for size " + tracks.size());
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // DeterministicClock: explicit, test-controlled time progression utilities
    public static class DeterministicClock {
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
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Player state machine: STOPPED/PLAYING/PAUSED transitions
    public static class Player {
        public enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }

        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
            this.currentIndex = -1; // No current track initially
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0; // Start with the first track if none selected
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
            currentIndex = -1; // Reset track selection
            positionMs = 0; // Reset position
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                throw new IllegalStateException("No current track");
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                positionMs = 0;
            } else if (targetMs > getDurationMs()) {
                positionMs = getDurationMs();
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetTrackState();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetTrackState();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop(); // End of track reached
                }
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
            return muted ? 0 : volume;
        }

        private void resetTrackState() {
            state = State.STOPPED;
            positionMs = 0;
        }
    }
}
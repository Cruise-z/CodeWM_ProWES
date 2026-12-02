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

        // Create player with the sample playlist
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
        System.out.println("Volume set to 50: " + player.getVolume());
        player.mute();
        System.out.println("Is Muted after mute(): " + player.isMuted());
        System.out.println("Effective Volume after mute(): " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Is Muted after unmute(): " + player.isMuted());
        System.out.println("Effective Volume after unmute(): " + player.getEffectiveVolume());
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
            tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for playlist of size " + tracks.size());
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
            nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Time cannot go backwards");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Player state machine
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
            currentIndex = -1; // No current track initially
            state = State.STOPPED;
            positionMs = 0;
            volume = 50; // Default volume
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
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
            currentIndex = -1;
            positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex == -1) {
                return positionMs;
            }
            long durationMs = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0;
            } else if (targetMs > durationMs) {
                positionMs = durationMs;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                return false;
            }
            currentIndex++;
            state = State.STOPPED;
            positionMs = 0;
            return true;
        }

        public boolean previous() {
            if (currentIndex <= 0) {
                return false;
            }
            currentIndex--;
            state = State.STOPPED;
            positionMs = 0;
            return true;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Time cannot go backwards");
            }
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop();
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
    }

    // Enum for Player states
    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
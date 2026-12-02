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

        // Demo usage of the player
        player.play();
        player.tick(3000); // Advance 3 seconds
        System.out.println("Current position: " + player.getPositionMs());
        player.seek(6000); // Seek to 6 seconds
        System.out.println("New position after seek: " + player.getPositionMs());
        player.next(); // Move to the next track
        System.out.println("Current track title: " + player.getCurrentTrack().getTitle());
        player.pause(); // Pause playback
        System.out.println("Player state after pause: " + player.getState());
        player.stop(); // Stop playback
        System.out.println("Player state after stop: " + player.getState());
    }

    // Media metadata entity
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
            }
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
    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            tracks = new ArrayList<>();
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
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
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
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Player state machine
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

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
            this.currentIndex = -1; // No track selected initially
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0; // Start with the first track if none is selected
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
                return 0;
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                targetMs = 0;
            } else if (targetMs > duration) {
                targetMs = duration;
            }
            positionMs = targetMs;
            if (targetMs == duration) {
                stop(); // Automatically stop at the end of the track
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                return false;
            }
            currentIndex++;
            positionMs = 0;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public boolean previous() {
            if (currentIndex <= 0) {
                return false;
            }
            currentIndex--;
            positionMs = 0;
            state = State.STOPPED; // Reset state after navigation
            return true;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop(); // Automatically stop at the end of the track
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            } else if (v > 100) {
                v = 100;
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
}
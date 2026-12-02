import java.util.ArrayList;
import java.util.List;

class Main {

    // Runtime entry point
    public static void main(String[] args) {
        // Create playlist
        Playlist playlist = new Playlist();
        
        // Create media tracks
        MediaTrack track1 = new MediaTrack("1", "Demo Track 1", 3000);
        MediaTrack track2 = new MediaTrack("2", "Demo Track 2", 4000);
        MediaTrack track3 = new MediaTrack("3", "Demo Track 3", 5000);
        
        // Add media tracks to playlist
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        // Create player with playlist
        Player player = new Player(playlist);
        
        // Play, tick, stop
        player.play();
        player.tick(1000); // 1 second into track1
        player.seek(2500); // Seek to 2.5 seconds into track1
        player.next(); // Go to track 2
        player.previous(); // Go back to track 1
        player.stop();

        // Mute and unmute
        player.setVolume(50);
        player.mute();
        player.unmute();
        
        // Getters
        State state = player.getState();
        long positionMs = player.getPositionMs();
        long durationMs = player.getDurationMs();
        MediaTrack currentTrack = player.getCurrentTrack();
        int currentIndex = player.getCurrentIndex();
        int effectiveVolume = player.getEffectiveVolume();
        boolean muted = player.isMuted();

        // Output some information about the player state
        System.out.println("Player State: " + state);
        System.out.println("Track Index: " + currentIndex);
        System.out.println("Track Duration (ms): " + durationMs);
        System.out.println("Track Position (ms): " + positionMs);
        System.out.println("Track Title: " + currentTrack.getTitle());
        System.out.println("Volume: " + effectiveVolume);
        System.out.println("Is Muted: " + muted);
    }

    // Enum for player state
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Data structure for media tracks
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

    // Data structure for playlists
    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new NullPointerException("Track cannot be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Deterministic clock for testing
    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            nowMs = 0L;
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

    // Player state machine
    static class Player {
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            if (pl == null) {
                throw new NullPointerException("Playlist cannot be null");
            }
            playlist = pl;
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0L;
            volume = 100; // Default volume
            muted = false;
        }

        public State getState() {
            return state;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return 0L;
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            return currentTrack.getDurationMs();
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

        public int getEffectiveVolume() {
            if (muted) {
                return 0;
            }
            return Math.min(Math.max(volume, 0), 100);
        }

        public boolean isMuted() {
            return muted;
        }

        public void play() {
            if (currentIndex < 0 || currentIndex >= playlist.size() || positionMs >= playlist.get(currentIndex).getDurationMs()) {
                return; // Cannot play beyond the end of a track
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
            currentIndex = 0;
            positionMs = 0L;
        }

        public void seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0; // Clamp to the beginning
            }
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return; // Cannot seek if no track is loaded
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            if (targetMs > currentTrack.getDurationMs()) {
                targetMs = currentTrack.getDurationMs(); // Clamp to the end of the track
            }
            positionMs = targetMs;
            if (state == State.PLAYING) {
                pause();
            }
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                play();
                return true;
            }
            currentIndex = playlist.size() - 1; // Ensure currentIndex does not go out of bounds
            state = State.STOPPED;
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                play();
                return true;
            }
            currentIndex = 0; // Ensure currentIndex does not go out of bounds
            state = State.STOPPED;
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING || deltaMs <= 0) {
                return; // Only progress when playing and deltaMs is positive
            }
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return; // Ensure there is a valid track
            }
            if (positionMs + deltaMs < currentTrack.getDurationMs()) {
                positionMs += deltaMs;
            } else {
                positionMs = currentTrack.getDurationMs(); // Cap position at the end of the track
                pause();
            }
        }

        public void setVolume(int v) {
            if (v >= 0 && v <= 100) {
                volume = v;
            }
        }

        public int getVolume() {
            return Math.min(Math.max(volume, 0), 100);
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }
    }
}
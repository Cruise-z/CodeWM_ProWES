import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Create a playlist and add media tracks
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 4000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Play the player
        player.play();
        player.tick(1000); // Simulate 1000ms passed
        System.out.println("Current track position: " + player.getPositionMs());

        // Pause the player
        player.pause();
        player.tick(1000); // Simulate another 1000ms passed
        System.out.println("Player is paused at position: " + player.getPositionMs());

        // Seek to 2000ms in the current track
        player.seek(2000);
        System.out.println("Seek to 2000ms, current track position: " + player.getPositionMs());

        // Play the player again
        player.play();
        player.tick(2000); // Simulate another 2000ms passed
        System.out.println("Player played for another 2000ms, current track position: " + player.getPositionMs());

        // Go to the next track
        player.next();
        System.out.println("Next track, current track title: " + player.getCurrentTrack().getTitle());

        // Mute and unmute the player
        player.setVolume(50);
        System.out.println("Set volume to 50, effective volume: " + player.getEffectiveVolume());
        player.mute();
        System.out.println("Player muted, effective volume: " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Player unmuted, effective volume: " + player.getEffectiveVolume());

        // Stop the player
        player.stop();
        System.out.println("Player stopped");
    }

    // Media metadata entity
    static class MediaTrack {
        private String id;
        private String title;
        private long durationMs;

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

    // Playlist model
    static class Playlist {
        private List<MediaTrack> tracks;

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
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Deterministic Clock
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
        private Playlist playlist;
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
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0) {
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
            positionMs = 0;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (playlist.size() > 0) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() > 0) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0;
            }
            if (targetMs > getDurationMs()) {
                targetMs = getDurationMs();
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs = seek(positionMs + deltaMs);
                if (positionMs == getDurationMs()) {
                    next(); // Automatically move to the next track
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            }
            if (v > 100) {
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
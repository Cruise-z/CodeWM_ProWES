
import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Runtime demo wiring
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1500));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));
        
        Player player = new Player(playlist);
        
        // Simple demo progression
        player.play();
        player.tick(500);
        player.pause();
        player.tick(200); // No progress while paused
        player.play();
        player.tick(600); // Position reaches track end
        player.next();
        player.play();
        player.setVolume(75);
        player.mute();
        player.unmute();
        
        // Example assertions for tests (would actually live in test harness)
        // assert player.getPositionMs() == 1500; // After 600ms tick when playing first track
        // assert player.getCurrentIndex() == 1;    // After transitioning to next track
        // assert player.getEffectiveVolume() == 75; // After changing volume and unmuting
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

    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Invalid track index: " + idx);
            }
            return tracks.get(idx);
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
                throw new IllegalArgumentException("Delta must be non-negative");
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
        private int volume = 100; // Default max volume
        private boolean muted = false;

        public Player(Playlist pl) {
            if (pl == null || pl.size() == 0) {
                throw new IllegalArgumentException("Playlist must not be null or empty");
            }
            this.playlist = pl;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state != State.PLAYING) {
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
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null || targetMs < 0 || targetMs > currentTrack.getDurationMs()) {
                // Clamp to bounds: [0..duration]
                positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop(); // Reset track position when changing tracks
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop(); // Reset track position when changing tracks
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            switch (state) {
                case PLAYING:
                    positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                    if (positionMs >= getDurationMs()) {
                        stop(); // Reached the end of the track, stop playback
                    }
                    break;
                case PAUSED:
                case STOPPED:
                default:
                    // No progression when stopped or paused
                    break;
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp to bounds: [0..100]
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
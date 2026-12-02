
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Play the playlist
        player.play();

        // Simulate time passing
        player.tick(500);
        System.out.println("Current position: " + player.getPositionMs() + "ms");

        // Stop the player
        player.stop();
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
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            if (track == null) {
                throw new NullPointerException("Track cannot be null");
            }
            tracks.add(track);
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

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new NullPointerException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0 || currentIndex < 0 || currentIndex >= playlist.size()) {
                return; // No track to play
            }
            state = State.PLAYING;
        }

        public void pause() {
            if (state != State.PLAYING) {
                return; // Cannot pause if not playing
            }
            state = State.PAUSED;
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
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < 0 || currentIndex >= playlist.size()) {
                return null; // No current track
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                return positionMs; // No track to seek
            }
            long duration = currentTrack.getDurationMs();
            positionMs = Math.max(0, Math.min(targetMs, duration));
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.PLAYING) {
                    play(); // Continue playing if previously playing
                } else {
                    state = State.STOPPED; // Stop if previously stopped or paused
                }
                return true;
            }
            stop(); // End of playlist
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.PLAYING) {
                    play(); // Continue playing if previously playing
                } else {
                    state = State.STOPPED; // Stop if previously stopped or paused
                }
                return true;
            }
            positionMs = 0L;
            return false; // At the beginning of the playlist
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state != State.PLAYING) {
                return; // Only advance position if playing
            }
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack == null) {
                stop(); // No track to play, stop
                return;
            }
            long duration = currentTrack.getDurationMs();
            positionMs = Math.min(positionMs + deltaMs, duration);
            if (positionMs >= duration) {
                stop(); // End of track, stop
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp volume to [0, 100]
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
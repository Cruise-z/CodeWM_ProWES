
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

        // Simulate time passing with ticks
        player.tick(500);
        System.out.println("Position after 500ms: " + player.getPositionMs());

        // Seek within the track
        player.seek(750);
        System.out.println("Position after seek to 750ms: " + player.getPositionMs());

        // Move to the next track
        player.next();
        System.out.println("Current track after next: " + player.getCurrentTrack().getTitle());

        // Pause and resume playback
        player.pause();
        System.out.println("State after pause: " + player.getState());
        player.play();
        System.out.println("State after play: " + player.getState());

        // Stop playback
        player.stop();
        System.out.println("State after stop: " + player.getState());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (id == null || title == null || durationMs < 0) {
                throw new IllegalArgumentException("Invalid media track parameters");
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
                throw new IllegalArgumentException("Track cannot be null");
            }
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds");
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

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = pl;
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
            positionMs = 0L;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentStateTrack() != null) {
                return currentStateTrack().getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentStateTrack();
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentStateTrack() != null) {
                positionMs = Math.max(0, Math.min(targetMs, currentStateTrack().getDurationMs()));
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                stop();
                currentIndex++;
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                stop();
                currentIndex--;
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return;
            }
            positionMs += deltaMs;
            if (positionMs >= getDurationMs()) {
                stop();
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100));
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

        private MediaTrack currentStateTrack() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
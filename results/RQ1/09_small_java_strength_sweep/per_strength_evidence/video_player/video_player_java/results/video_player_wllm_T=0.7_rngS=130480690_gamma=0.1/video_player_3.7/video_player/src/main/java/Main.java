
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo 1", 1500));
        playlist.add(new MediaTrack("t2", "Demo 2", 2000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demonstrate usage of player
        player.play();
        player.tick(500);
        player.seek(1000);
        player.next();
        player.setVolume(75);
        player.mute();

        // Print some status
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());
        System.out.println("Player position: " + player.getPositionMs() + "ms");
        System.out.println("Player volume: " + player.getEffectiveVolume());
        System.out.println("Player state: " + player.getState());
    }

    // Enum representing the state of the Player
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    // Class representing a media track
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0); // Ensure duration is non-negative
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

    // Class representing a playlist of media tracks
    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {
        }

        public void add(MediaTrack t) {
            if (t != null) {
                tracks.add(t);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Class providing a controlled, deterministic clock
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
            nowMs += Math.max(deltaMs, 0);
            return nowMs;
        }
    }

    // Class representing a media player
    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 50; // Default volume level
        private boolean muted = false;

        public Player(Playlist pl) {
            this.playlist = pl;
            if (pl == null || pl.size() == 0) {
                this.state = State.STOPPED;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStateIsValid() && state == State.PAUSED) {
                state = State.PLAYING;
            } else if (currentStateIsValid() && state == State.STOPPED) {
                state = State.PLAYING;
                positionMs = 0;
            }
        }

        public void pause() {
            if (currentStateIsValid() && state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentStateIsValid()) {
                state = State.STOPPED;
                positionMs = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentStateIsValid()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0, Math.min(targetMs, duration));
            return positionMs;
        }

        public boolean next() {
            if (currentStateIsValid() && currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop();
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentStateIsValid() && currentIndex > 0) {
                currentIndex--;
                stop();
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (currentStateIsValid() && state == State.PLAYING) {
                positionMs += Math.max(deltaMs, 0);
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Clamp volume to [0..100]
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

        private boolean currentStateIsValid() {
            return playlist != null && playlist.size() > 0;
        }
    }
}

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example demo usage
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new MediaTrack("track2", "Sample Track 2", 4000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // 2 seconds of playback
        player.pause();
        player.tick(1000); // Additional second, but won't progress due to being paused
        player.setVolume(75);
        player.mute();
        player.unmute();
        player.seek(6000); // Seek beyond track duration should clamp to track end
        player.next();       // Move to next track, which is track2
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs);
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

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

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
            nowMs += Math.max(0, deltaMs);
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 50;
        private boolean muted = false;

        public Player(Playlist pl) {
            this.playlist = pl;
            if (pl.size() == 0) {
                this.state = State.STOPPED;
            } else {
                this.state = State.PAUSED;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentStatePermitsTransition()) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (currentStatePermitsTransition()) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentStatePermitsTransition()) {
                this.state = State.STOPPED;
                this.positionMs = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long clampedPosition = Math.min(Math.max(0, targetMs), getDurationMs());
            this.positionMs = clampedPosition;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                stop();
                this.currentIndex++;
                this.positionMs = 0;
                this.state = State.PAUSED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                stop();
                this.currentIndex--;
                this.positionMs = 0;
                this.state = State.PAUSED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (this.state == State.PLAYING) {
                this.positionMs += Math.max(0, deltaMs);
                if (this.positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            this.volume = Math.min(Math.max(0, v), 100);
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }

        private boolean currentStatePermitsTransition() {
            return this.state != (State.STOPPED || (this.state == State.STOPPED && currentIndex >= playlist.size()));
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
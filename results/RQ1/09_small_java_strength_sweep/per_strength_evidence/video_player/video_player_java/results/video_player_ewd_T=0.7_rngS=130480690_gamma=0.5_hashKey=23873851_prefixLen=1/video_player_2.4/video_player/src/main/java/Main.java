import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo usage of the player
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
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
            this.tracks.add(track);
        }

        public int size() {
            return this.tracks.size();
        }

        public MediaTrack get(int idx) {
            return this.tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(this.tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
        }

        public long now() {
            return this.nowMs;
        }

        public void reset() {
            this.nowMs = 0L;
        }

        public long advance(long deltaMs) {
            this.nowMs += deltaMs;
            return this.nowMs;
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
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;
            this.muted = false;
        }

        public State getState() {
            return this.state;
        }

        public void play() {
            if (currentIndex == -1 && this.playlist.size() > 0) {
                this.currentIndex = 0;
            }
            if (currentIndex != -1) {
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (this.state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            this.state = State.STOPPED;
            this.currentIndex = -1;
            this.positionMs = 0L;
        }

        public long getPositionMs() {
            return this.positionMs;
        }

        public long getDurationMs() {
            if (currentIndex != -1) {
                return this.playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex != -1) {
                return this.playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return this.currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex != -1) {
                this.positionMs = Math.min(Math.max(0L, targetMs), this.getDurationMs());
                return this.positionMs;
            }
            return -1L;
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < this.playlist.size()) {
                this.currentIndex++;
                this.positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                this.currentIndex--;
                this.positionMs = 0L;
                this.state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (this.state == State.PLAYING) {
                this.positionMs = Math.min(this.positionMs + deltaMs, this.getDurationMs());
                if (this.positionMs == this.getDurationMs()) {
                    this.stop();
                }
            }
        }

        public void setVolume(int v) {
            this.volume = Math.min(Math.max(0, v), 100);
        }

        public int getVolume() {
            return this.volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
        }

        public boolean isMuted() {
            return this.muted;
        }

        public int getEffectiveVolume() {
            return this.muted ? 0 : this.volume;
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
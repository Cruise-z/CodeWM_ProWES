import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo", 1000));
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
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
            }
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
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            } else {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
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
                throw new IllegalArgumentException("Delta cannot be negative");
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
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && state != State.PLAYING) {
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
            if (!playlist.all().isEmpty()) {
                return getCurrentTrack().getDurationMs();
            } else {
                return 0L;
            }
        }

        public MediaTrack getCurrentTrack() {
            if (!playlist.all().isEmpty() && currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            } else {
                return null;
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (!playlist.all().isEmpty()) {
                long clampedPosition = Math.min(Math.max(targetMs, 0L), getDurationMs());
                positionMs = clampedPosition;
                if (clampedPosition >= getDurationMs() && state == State.PLAYING) {
                    state = State.STOPPED;
                    positionMs = 0L;
                    if (!next()) {
                        stop();
                    }
                }
                return positionMs;
            } else {
                return 0L;
            }
        }

        public boolean next() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size() - 1) {
                currentIndex++;
                state = State.STOPPED;
                positionMs = 0L;
                return true;
            } else {
                return false;
            }
        }

        public boolean previous() {
            if (!playlist.all().isEmpty() && currentIndex > 0) {
                currentIndex--;
                state = State.STOPPED;
                positionMs = 0L;
                return true;
            } else {
                return false;
            }
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = 0L;
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            this.volume = Math.min(Math.max(v, 0), 100);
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
    }
}
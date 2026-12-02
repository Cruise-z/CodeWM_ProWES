import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo usage of the player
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
        private final int maxSize;

        public Playlist() {
            this.tracks = new ArrayList<>();
            this.maxSize = Integer.MAX_VALUE; // Assuming no practical upper limit unless specified
        }

        public void add(MediaTrack track) {
            if (tracks.size() < maxSize) {
                tracks.add(track);
            } else {
                throw new IllegalStateException("Playlist is full");
            }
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

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            this.nowMs = 0L;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            this.nowMs += deltaMs;
            return nowMs;
        }
    }

    static enum State {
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

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1) {
                if (playlist.size() > 0) {
                    currentIndex = 0;
                    positionMs = 0L;
                    state = State.PLAYING;
                }
            } else if (state == State.PAUSED || state == State.STOPPED) {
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
            currentIndex = -1;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED; // Reset state after navigation
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED; // Reset state after navigation
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs > duration) {
                    positionMs = duration;
                    state = State.STOPPED; // Stop at end of track
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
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
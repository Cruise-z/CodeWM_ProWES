import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Demo usage of Player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Track One", 2000));
        playlist.add(new MediaTrack("track2", "Track Two", 3000));

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
    }

    static class MediaTrack {
        final String id;
        final String title;
        final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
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

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class DeterministicClock {
        private long nowMs = 0L;

        public DeterministicClock() {}

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // default volume
        private boolean muted = false;

        public Player(Playlist playlist) {
            this.playlist = playlist;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.STOPPED && playlist.size() > 0) {
                state = State.PLAYING;
            } else if (state == State.PAUSED) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (state != State.STOPPED) {
                state = State.STOPPED;
                positionMs = 0L;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).durationMs;
            }
            return 0L;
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
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }

            if (state == State.STOPPED && positionMs > 0) {
                state = State.PAUSED; // seek into the middle of a stopped track
            }

            return positionMs;
        }

        public boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                state = State.STOPPED; // Reset state after changing track
                positionMs = 0L;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                state = State.STOPPED; // Reset state after changing track
                positionMs = 0L;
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
                    state = State.STOPPED; // stop at the end of the track
                }
            }
        }

        public void setVolume(int v) {
            if (v >= 0 && v <= 100) {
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
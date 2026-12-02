import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Demo usage of Player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("track1", "Track One", 2500));
        playlist.add(new MediaTrack("track2", "Track Two", 3000));

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.next();
        player.seek(2000);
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
        private final static int DEFAULT_PLAYLIST_SIZE = 0;

        public Playlist() {
            this.tracks = new ArrayList<>(DEFAULT_PLAYLIST_SIZE);
        }

        public void add(MediaTrack track) {
            if (track == null) {
                throw new NullPointerException("Track cannot be null");
            }
            this.tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= size()) {
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs = 0L;

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta time cannot be negative: " + deltaMs);
            }
            nowMs += deltaMs;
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
        private final DeterministicClock clock;
        private int currentIndex = -1;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50;
        private boolean muted = false;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new NullPointerException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.clock = new DeterministicClock();
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < 0 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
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
            return currentIndex >= 0 && currentIndex < playlist.size() ? playlist.get(currentIndex).durationMs : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentIndex >= 0 && currentIndex < playlist.size() ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                long trackDuration = playlist.get(currentIndex).durationMs;
                positionMs = targetMs > 0 ? Math.min(targetMs, trackDuration) : 0;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex >= 0 && currentIndex + 1 < playlist.size()) {
                stop();
                currentIndex += 1;
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex >= 0 && currentIndex - 1 >= 0) {
                stop();
                currentIndex -= 1;
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                clock.advance(deltaMs);
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = getDurationMs();
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be in [0-100]: " + v);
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
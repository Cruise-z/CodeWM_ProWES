import java.util.ArrayList;
import java.util.List;

enum State {
    STOPPED,
    PLAYING,
    PAUSED
}

class Main {
    public static void main(String[] args) {
        // Demo usage of Player
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.pause();
        player.tick(200);
        player.resume();
        player.tick(300);
        player.stop();
        player.next();
        player.play();
        player.seek(500);
        player.setVolume(75);
        player.mute();
        player.unmute();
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

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new NullPointerException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = -1; // No track selected initially
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.PAUSED || state == State.STOPPED) {
                if (currentIndex < 0 || currentIndex >= playlist.size()) {
                    currentIndex = 0; // Start from the first track if nothing is selected
                }
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void resume() {
            if (state == State.PAUSED) {
                state = State.PLAYING;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return currentIndex >= 0 && currentIndex < playlist.size() ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                long duration = currentTrack.getDurationMs();
                positionMs = Math.max(0L, Math.min(targetMs, duration));
            } else {
                positionMs = 0L;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long duration = getDurationMs();
                positionMs = Math.min(positionMs + deltaMs, duration);
                if (positionMs == duration) {
                    stop();
                }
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
    }
}
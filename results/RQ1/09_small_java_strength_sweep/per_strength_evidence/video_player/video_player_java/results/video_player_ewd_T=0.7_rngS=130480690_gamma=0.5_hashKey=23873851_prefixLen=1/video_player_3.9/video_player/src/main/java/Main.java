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
                throw new IllegalArgumentException("Track cannot be null");
            }
            this.tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= size()) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(this.tracks);
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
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
                throw new IllegalArgumentException("Delta time cannot be negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private final DeterministicClock clock;
        private int currentIndex = -1;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 100;
        private boolean muted = false;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.clock = new DeterministicClock();
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }

            if (currentIndex != -1 && positionMs < playlist.get(currentIndex).durationMs) {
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
                return playlist.get(currentIndex).durationMs;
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
            if (currentIndex != -1) {
                targetMs = Math.max(0L, Math.min(targetMs, playlist.get(currentIndex).durationMs));
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < playlist.size()) {
                stop();  // Stop current track
                currentIndex++;
                play();  // Start next track
                return true;
            }
            stop();  // Stop player if no next track
            return false;
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                stop();  // Stop current track
                currentIndex--;
                play();  // Start previous track
                return true;
            }
            stop();  // Stop player if no previous track
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                clock.advance(deltaMs);
                positionMs = Math.min(clock.now(), playlist.get(currentIndex).durationMs);

                if (clock.now() >= playlist.get(currentIndex).durationMs) {
                    stop();  // Stop at end of current track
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
            if (!muted) {
                muted = true;
            }
        }

        public void unmute() {
            if (muted) {
                muted = false;
            }
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }
    }
}
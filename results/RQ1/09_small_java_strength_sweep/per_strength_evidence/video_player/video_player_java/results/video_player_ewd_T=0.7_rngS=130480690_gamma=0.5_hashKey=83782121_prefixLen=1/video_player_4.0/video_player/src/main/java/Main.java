import java.util.ArrayList;
import java.util.List;

class Main {

    public static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }
    }

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException();
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Advance value must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static enum State {
        STOPPED, PLAYING, PAUSED
    }

    public static class Player {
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
            currentIndex = -1;
            state = State.STOPPED;
            positionMs = 0;
            volume = 50;
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex != -1) {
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
            positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0;
            }
            return getCurrentTrack().durationMs;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex == -1) {
                return positionMs;
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0;
            } else if (targetMs > duration) {
                stop();
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < playlist.size()) {
                currentIndex++;
                stop();
                play();
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                currentIndex--;
                stop();
                play();
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Tick delta must be non-negative");
            }
            if (state == State.PLAYING) {
                if (seek(positionMs + deltaMs) == getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be between 0 and 100");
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

    public static void main(String[] args) {
        Playlist pl = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Track 1", 10000);
        MediaTrack track2 = new MediaTrack("2", "Track 2", 15000);

        pl.add(track1);
        pl.add(track2);

        Player player = new Player(pl);
        player.play();
        player.tick(5000); // Advance position by 5 seconds
        System.out.println("Current Track: " + player.getCurrentTrack().title + ", Position: " + player.getPositionMs());
        player.next(); // Move to next track
        System.out.println("Current Track: " + player.getCurrentTrack().title + ", Position: " + player.getPositionMs());
        player.seek(2000); // Seek to 2 seconds
        System.out.println("Seeked Position: " + player.getPositionMs());
        player.pause(); // Pause playback
        System.out.println("State after Pause: " + player.getState());
        player.stop(); // Stop playback
        System.out.println("State after Stop: " + player.getState());
        System.out.println("Finished demo run");
    }
}
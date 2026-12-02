import java.util.ArrayList;
import java.util.List;

public class Main {
    public static class MediaTrack {
        private String id;
        private String title;
        private long durationMs;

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

    public static class Playlist {
        private List<MediaTrack> tracks;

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
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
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
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static class Player {
        private Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // default volume
            this.muted = false; // default not muted
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && currentIndex == -1) {
                currentIndex = 0;
                positionMs = 0;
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
            return playlist.get(currentIndex).getDurationMs();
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
                return 0;
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0;
            } else if (targetMs > duration) {
                positionMs = duration;
                stop();
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                return false;
            }
            currentIndex++;
            stop();
            return true;
        }

        public boolean previous() {
            if (currentIndex == -1 || currentIndex <= 0) {
                return false;
            }
            currentIndex--;
            stop();
            return true;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = getDurationMs();
                    stop();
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
            return isMuted() ? 0 : volume;
        }

        public enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 3000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(1500);
        System.out.println("Position: " + player.getPositionMs()); // Expected: 1500
        System.out.println("State: " + player.getState()); // Expected: PLAYING

        player.next();
        System.out.println("Current Track Title: " + player.getCurrentTrack().getTitle()); // Expected: Demo Track 2
        System.out.println("Duration: " + player.getDurationMs()); // Expected: 4000

        player.seek(5000);
        System.out.println("Position: " + player.getPositionMs()); // Expected: 4000
        System.out.println("State: " + player.getState()); // Expected: STOPPED
    }
}
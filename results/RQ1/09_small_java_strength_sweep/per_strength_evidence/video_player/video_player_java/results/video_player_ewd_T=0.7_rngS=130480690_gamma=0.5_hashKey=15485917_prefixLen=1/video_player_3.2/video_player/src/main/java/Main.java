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
        private List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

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
            playlist = pl;
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0;
            volume = 100;
            muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && currentIndex >= 0 && currentIndex < playlist.size()) {
                if (state == State.PAUSED) {
                    state = State.PLAYING;
                } else if (state == State.STOPPED) {
                    state = State.PLAYING;
                    positionMs = 0;
                }
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (!playlist.all().isEmpty() && currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (!playlist.all().isEmpty() && currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (!playlist.all().isEmpty() && currentIndex >= 0 && currentIndex < playlist.size()) {
                long duration = getDurationMs();
                targetMs = Math.max(0, Math.min(targetMs, duration));
                positionMs = targetMs;
                return positionMs;
            }
            return 0;
        }

        public boolean next() {
            if (!playlist.all().isEmpty() && currentIndex >= 0) {
                currentIndex++;
                if (currentIndex >= playlist.size()) {
                    currentIndex = 0;
                    state = State.STOPPED;
                    positionMs = 0;
                    return false;
                }
                positionMs = 0;
                play(); // Auto-play next track if currently playing
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (!playlist.all().isEmpty() && currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                play(); // Auto-play previous track if currently playing
                return true;
            }
            if (!playlist.all().isEmpty() && currentIndex == 0) {
                currentIndex = 0;
                positionMs = 0;
                play(); // Stay at first track if currently playing
                return false;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    state = State.STOPPED;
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
        player.tick(1500);  // Simulate 1500ms playback

        System.out.println("Current state: " + player.getState());
        System.out.println("Current position: " + player.getPositionMs() + " ms");
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());

        player.next();
        System.out.println("After next track:");
        System.out.println("Current state: " + player.getState());
        System.out.println("Current position: " + player.getPositionMs() + " ms");
        System.out.println("Current track: " + player.getCurrentTrack().getTitle());
    }
}
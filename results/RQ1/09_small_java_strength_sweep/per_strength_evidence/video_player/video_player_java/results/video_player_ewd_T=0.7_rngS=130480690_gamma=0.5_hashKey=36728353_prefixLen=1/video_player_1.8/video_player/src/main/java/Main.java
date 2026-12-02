import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstration of the player functionality
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 4000));

        Player player = new Player(playlist);
        player.play();
        player.tick(1000);
        System.out.println("Position after 1 second: " + player.getPositionMs() + "ms");
        player.pause();
        player.tick(500);
        System.out.println("Position after pausing and ticking 500ms: " + player.getPositionMs() + "ms");
        player.stop();
        System.out.println("Position after stopping: " + player.getPositionMs() + "ms");

        player.setVolume(75);
        System.out.println("Volume set to: " + player.getVolume());
        player.mute();
        System.out.println("Effective volume after muting: " + player.getEffectiveVolume());
        player.unmute();
        System.out.println("Effective volume after unmuting: " + player.getEffectiveVolume());

        player.seek(2000);
        System.out.println("Position after seeking to 2000ms: " + player.getPositionMs() + "ms");

        player.next();
        System.out.println("Current track after moving to next: " + player.getCurrentTrack().getTitle());

        player.previous();
        System.out.println("Current track after moving to previous: " + player.getCurrentTrack().getTitle());
    }

    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0);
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
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
        private long nowMs = 0;

        public DeterministicClock() {}

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0;
        private int volume = 50;
        private boolean muted = false;

        public Player(Playlist pl) {
            this.playlist = pl;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.STOPPED) {
                if (!playlist.all().isEmpty()) {
                    state = State.PLAYING;
                }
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
            state = State.STOPPED;
            positionMs = 0;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size()) {
                MediaTrack currentTrack = playlist.get(currentIndex);
                positionMs = Math.min(Math.max(targetMs, 0), currentTrack.getDurationMs());
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                state = State.STOPPED;
                positionMs = 0;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                state = State.STOPPED;
                positionMs = 0;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    positionMs = 0;
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100);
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

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
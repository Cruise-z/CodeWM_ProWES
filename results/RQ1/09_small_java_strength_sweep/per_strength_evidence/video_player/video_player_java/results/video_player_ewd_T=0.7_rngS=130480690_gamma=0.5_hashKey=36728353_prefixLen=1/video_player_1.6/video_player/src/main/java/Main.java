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
            this.durationMs = Math.max(durationMs, 0); // Ensure duration is non-negative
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
            }
            throw new IndexOutOfBoundsException("Track index out of bounds: " + idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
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
            if (deltaMs >= 0) {
                nowMs += deltaMs;
            } else {
                throw new IllegalArgumentException("Delta must be non-negative: " + deltaMs);
            }
            return nowMs;
        }
    }

    public static class Player {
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
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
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
            if (targetMs >= 0 && targetMs <= duration) {
                positionMs = targetMs;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = 0L;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                long duration = getDurationMs();
                if (newPosition >= duration) {
                    positionMs = duration;
                    state = State.STOPPED;
                } else {
                    positionMs = newPosition;
                }
            }
        }

        public void setVolume(int v) {
            if (v >= 0 && v <= 100) {
                volume = v;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = 0;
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

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
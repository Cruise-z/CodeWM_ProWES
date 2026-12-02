import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstration of basic player functionality
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 1000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 1500);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500); // Advance 500ms
        System.out.println("Position after tick: " + player.getPositionMs()); // Should print 500
        System.out.println("Current Track Title: " + player.getCurrentTrack().getTitle()); // Should print "Song One"

        player.next();
        System.out.println("Current Track Title after next: " + player.getCurrentTrack().getTitle()); // Should print "Song Two"

        player.seek(1200); // Seek past duration of second track
        System.out.println("Position after seek: " + player.getPositionMs()); // Should print 1500 (end of track)

        player.stop();
        System.out.println("State after stop: " + player.getState()); // Should print STOPPED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
            if (this.durationMs < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
            }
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

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for playlist size " + tracks.size());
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
            this.nowMs = 0;
        }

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

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() == 0) {
                throw new IllegalStateException("Cannot play from an empty playlist");
            }
            state = State.PLAYING;
        }

        public void pause() {
            state = State.PAUSED;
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
            if (playlist.size() == 0) {
                return 0;
            }
            return getCurrentTrack().getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (playlist.size() == 0) {
                throw new IllegalStateException("No tracks in the playlist");
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                targetMs = 0;
            } else if (targetMs > duration) {
                targetMs = duration;
            }
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop(); // Reset position and stop playing
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop(); // Reset position and stop playing
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state != State.PLAYING) {
                return;
            }
            long duration = getDurationMs();
            long newPosition = positionMs + deltaMs;
            if (newPosition >= duration) {
                stop();
            } else {
                positionMs = newPosition;
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            } else if (v > 100) {
                v = 100;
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
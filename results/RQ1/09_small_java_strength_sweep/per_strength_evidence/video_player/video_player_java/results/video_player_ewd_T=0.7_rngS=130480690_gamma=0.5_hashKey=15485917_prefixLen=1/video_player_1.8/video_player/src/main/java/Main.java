import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demonstrate Player functionality with a simple playlist
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 3000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(1500);  // Halfway through track 1
        System.out.println("Current position after tick(1500): " + player.getPositionMs());
        
        player.next();  // Move to track 2
        player.tick(1000);  // First second of track 2
        System.out.println("Current position after next() and tick(1000): " + player.getPositionMs());

        player.seek(2000);  // Seek to the middle of track 2
        System.out.println("Current position after seek(2000): " + player.getPositionMs());

        player.previous();  // Move back to track 1
        System.out.println("Current track after previous(): " + player.getCurrentTrack().getTitle());

        player.setVolume(75);
        System.out.println("Volume after setVolume(75): " + player.getVolume());
        
        player.mute();
        System.out.println("Effective volume after mute(): " + player.getEffectiveVolume());
        
        player.unmute();
        System.out.println("Effective volume after unmute(): " + player.getEffectiveVolume());
        
        player.stop();
        System.out.println("Player state after stop(): " + player.getState());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }

        String getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks = new ArrayList<>();

        Playlist() {}

        void add(MediaTrack t) {
            tracks.add(t);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds: " + idx);
            }
            return tracks.get(idx);
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            nowMs = 0;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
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

        Player(Playlist pl) {
            playlist = pl;
            currentIndex = 0;
            state = State.STOPPED;
            positionMs = 0;
            volume = 50;  // Default volume
            muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (!playlist.all().isEmpty() && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (playlist.size() == 0 || currentIndex >= playlist.size()) {
                return 0;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        MediaTrack getCurrentTrack() {
            if (playlist.size() == 0 || currentIndex >= playlist.size()) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0;
            }
            long duration = getDurationMs();
            if (targetMs > duration) {
                targetMs = duration;
            }
            positionMs = targetMs;
            return positionMs;
        }

        boolean next() {
            if (currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        boolean previous() {
            if (currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            muted = true;
        }

        void unmute() {
            muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
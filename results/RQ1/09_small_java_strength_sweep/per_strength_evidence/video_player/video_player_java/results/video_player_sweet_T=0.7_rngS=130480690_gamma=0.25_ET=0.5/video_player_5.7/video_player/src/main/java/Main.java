import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Bootstrap demo player with a sample playlist
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 6000));

        Player player = new Player(playlist);
        player.play();
        player.tick(2000); // Advance 2 seconds
        player.play();
        player.tick(2500); // Advance 2.5 seconds more, past track 1's duration
        player.next();       // Move to track 2
        player.play();
        player.mute();
        player.setVolume(75);
        player.seek(2000);   // Seek to 2 seconds
        player.next();       // Reached end of playlist, go back to STOPPED state
        player.previous();   // Back to track 2
        player.previous();   // Back to track 1
        player.stop();
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure non-negative duration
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
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

        void add(MediaTrack t) {
            tracks.add(t);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            this.nowMs = 0;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0;
        }

        long advance(long deltaMs) {
            nowMs += Math.max(0, deltaMs); // Advance forward, ignoring negative delta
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
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50; // Default volume 50%
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentState().getDurationMs() == 0 || positionMs >= currentState().getDurationMs()) {
                stop();
            } else if (state != State.PLAYING) {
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
            currentIndex = 0;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = currentState();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            MediaTrack currentTrack = currentState();
            if (currentTrack != null) {
                positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                stop();
                return true;
            }
            stop();
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                stop();
                return true;
            }
            stop();
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs = Math.min(positionMs + deltaMs, getDurationMs());
                if (positionMs >= getDurationMs()) {
                    positionMs = 0;
                    currentState(); // Ensures we advance currentIndex on natural track finish
                    stop();
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Volume between 0 and 100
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
            return muted ? 0 : volume;
        }

        private MediaTrack currentState() {
            MediaTrack result = playlist.get(currentIndex);
            if (result == null || positionMs >= result.getDurationMs()) {
                stop();
            }
            return playlist.get(currentIndex);
        }
    }
}
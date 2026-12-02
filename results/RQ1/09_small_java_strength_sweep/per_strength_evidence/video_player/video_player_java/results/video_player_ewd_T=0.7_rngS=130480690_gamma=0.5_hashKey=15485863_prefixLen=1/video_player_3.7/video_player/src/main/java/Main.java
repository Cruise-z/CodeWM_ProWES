import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Second Track", 1500);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();

        // Demonstrate navigation and seek
        player.next();
        player.seek(2000);
        player.previous();
        player.mute();
        player.setVolume(50);
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs > 0 ? durationMs : 0;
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

        void add(MediaTrack track) {
            if (track != null) {
                tracks.add(track);
            }
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Track index out of bounds");
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            this.nowMs = 0L;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0L;
        }

        long advance(long deltaMs) {
            if (deltaMs > 0) {
                nowMs += deltaMs;
            }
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

        Player(Playlist playlist) {
            this.playlist = playlist != null ? playlist : new Playlist();
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100;
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            state = State.PLAYING;
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0, Math.min(duration, targetMs));
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                play();
                return true;
            } else {
                currentIndex = -1;
                state = State.STOPPED;
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                play();
                return true;
            } else if (currentIndex == 0) {
                currentIndex = -1;
                state = State.STOPPED;
                return true;
            } else {
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING && currentIndex >= 0 && currentIndex < playlist.size()) {
                long newPosition = seek(getPositionMs() + deltaMs);
                if (newPosition == getDurationMs()) {
                    stop();
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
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

        enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }
    }
}
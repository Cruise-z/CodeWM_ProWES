import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist and add tracks
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 3000));

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demonstrate play, tick, stop
        player.play();
        player.tick(500);
        player.stop();

        // Additional demonstration of seek, next, previous, volume, and mute
        player.seek(1500);
        player.next();
        player.previous();
        player.setVolume(75);
        player.mute();
        player.unmute();
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure non-negative duration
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
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds");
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
            nowMs += Math.max(0, deltaMs); // Ensure non-negative delta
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
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state != State.PLAYING) {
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
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0;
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
            positionMs = Math.min(Math.max(0, targetMs), duration);
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += Math.max(0, deltaMs); // Ensure non-negative delta
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    state = State.STOPPED;
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(0, v), 100); // Clamp volume between 0 and 100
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
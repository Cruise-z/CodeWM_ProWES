import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player
        Player player = new Player(playlist);
        
        // Play, tick, and stop
        player.play();
        player.tick(500L);  // Play for 500ms
        player.stop();

        // Seek and navigate
        player.seek(1500L); // Seek to 1500ms
        player.next();        // Go to the next track
        player.previous();    // Go to the previous track

        // Volume control
        player.setVolume(50);   // Set volume to 50
        player.mute();        // Mute the player
        player.unmute();      // Unmute the player
    }

    // Media metadata entity
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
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

    // Playlist model
    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

        void add(MediaTrack track) {
            tracks.add(track);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    // Deterministic clock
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
            nowMs += deltaMs;
            return nowMs;
        }
    }

    // Player state machine
    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume level
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex == -1 && !playlist.all().isEmpty()) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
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
            positionMs = 0L;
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
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.PAUSED) {
                    state = State.STOPPED;
                }
                return true;
            }
            stop();
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.PAUSED) {
                    state = State.STOPPED;
                }
                return true;
            }
            stop();
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                long duration = getDurationMs();
                if (newPosition >= duration) {
                    positionMs = duration;
                    stop();
                } else {
                    positionMs = newPosition;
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
}
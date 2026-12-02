import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    void setUp() {
        track1 = new MediaTrack("t1", "Demo", 1000L);
        track2 = new MediaTrack("t2", "Second Track", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    void testPlayAndTick() {
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.tick(600L); // Exceed track duration, should pause and set position to track duration
        assertEquals(State.PAUSED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testStop() {
        player.play();
        player.tick(500L);

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs()); // Position should be reset to start of track
    }

    @Test
    void testNextTrack() {
        player.play();
        player.tick(1000L); // Play first track to the end, player should pause automatically and go to the next track
        assertEquals(State.PAUSED, player.getState());
        assertEquals(1L, player.getCurrentIndex());

        player.tick(1L); // Play a small amount of time in the next track
        assertEquals(State.PLAYING, player.getState());
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(1L, player.getPositionMs());
    }

    @Test
    void testPreviousTrack() {
        player.next(); // Go to the next track
        assertEquals(1L, player.getCurrentIndex());

        player.previous(); // Go back to the previous track
        assertEquals(0L, player.getCurrentIndex());
    }

    @Test
    void testNavigationBounds() {
        assertFalse(player.previous()); // Attempting to navigate previous on first track
        assertEquals(State.STOPPED, player.getState()); // Player should be stopped after failed navigation
        assertEquals(0L, player.getCurrentIndex()); // Current index remains at 0

        player.tick(1000L); // Play first track to the end, player should pause automatically and go to the next track
        assertEquals(State.PAUSED, player.getState());
        assertEquals(1L, player.getCurrentIndex());

        player.tick(2001L); // Play next track beyond its duration, player should pause automatically and remain at last track
        assertFalse(player.next()); // Attempting to navigate next past the last track
        assertEquals(State.PAUSED, player.getState()); // Player should be stopped after failed navigation
        assertEquals(1L, player.getCurrentIndex()); // Current index remains at last track
    }

    @Test
    void testSeekClamping() {
        player.play();
        player.tick(100L);

        player.seek(-1L); // Seeking to below lower bound, expect clamped to 0
        assertEquals(0L, player.getPositionMs());

        player.tick(100L);

        player.seek(1100L); // Seeking beyond upper bound, expect clamped to track duration
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        player.setVolume(-1); // Setting below lower bound, expect clamped to 0
        assertEquals(0, player.getVolume());

        player.setVolume(110); // Setting above upper bound, expect clamped to 100
        assertEquals(100, player.getVolume());

        player.setVolume(50); // Valid volume level
        assertEquals(50, player.getVolume());

        player.mute(); // Expecting volume level to be 0
        assertEquals(0, player.getEffectiveVolume());

        player.unmute(); // Expecting volume level to be restored to previous
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        player.setVolume(75); // Changing volume while muted
        assertEquals(75, player.getVolume()); // Internal volume level changes
        assertEquals(0, player.getEffectiveVolume()); // Effective volume still 0 because muted
        player.unmute(); // Expecting volume level to be restored to previous
        assertEquals(75, player.getEffectiveVolume()); // Effective volume restored
    }

    // Nested classes for test purposes. These are copied from Main.java to ensure independence.
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id != null ? id : "";
            this.title = title != null ? title : "";
            this.durationMs = durationMs >= 0 ? durationMs : 0L;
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
            this.tracks = new java.util.ArrayList<>();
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
            return new java.util.ArrayList<>(tracks);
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
            if (deltaMs > 0L) {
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
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100;
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex >= playlist.size()) {
                currentIndex = 0;
            }
            state = State.PLAYING;
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            resetPosition();
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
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
            long clampLower = 0L;
            long clampUpper = getDurationMs();
            positionMs = Math.max(Math.min(targetMs, clampUpper), clampLower);
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetPosition();
                play();
                return true;
            } else {
                resetPosition();
                stop();
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetPosition();
                play();
                return true;
            } else {
                resetPosition();
                play();
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(getPositionMs() + deltaMs);
                if (newPosition == getDurationMs()) {
                    pause();
                    positionMs = newPosition;
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(Math.min(v, 100), 0);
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

        void resetPosition() {
            positionMs = 0L;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
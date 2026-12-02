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
    void testPlayAndTickStateMachine() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());

        player.tick(600L); // Play for another 600ms, reaching the end
        assertEquals(State.PAUSED, player.getState());
        assertEquals(1000L, player.getPositionMs()); // Clamps at track duration

        player.tick(1L); // Advance beyond end-of-track, checks stop transition
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    void testSeekNavigationBounds() {
        player.play();
        
        player.seek(500L); // Seek within the track duration
        assertEquals(500L, player.getPositionMs());

        player.seek(-1L); // Seek below 0ms clamps at 0ms
        assertEquals(0L, player.getPositionMs());

        player.seek(1100L); // Seek above duration clamps at track duration
        assertEquals(1000L, player.getPositionMs());

        player.stop(); // Move to the next track
        player.next();

        player.seek(2100L); // Seek above duration clamps at track duration
        assertEquals(2000L, player.getPositionMs());
    }

    @Test
    void testNextPreviousNavigationBounds() {
        player.stop(); // Initial state is stopped

        assertFalse(player.next()); // Can't navigate next from initial state
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        player.play(); // Play first track
        player.tick(1001L); // Move past the end-of-first-track

        assertTrue(player.next()); // Navigates to second track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Can't navigate next from second track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Navigates to first track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Can't navigate previous from first track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        player.setVolume(-1); // Volume below 0 clamps at 0
        assertEquals(0, player.getVolume());

        player.setVolume(110); // Volume above 100 clamps at 100
        assertEquals(100, player.getVolume());

        player.setVolume(75); // Valid volume level
        assertEquals(75, player.getVolume());

        player.mute(); // Player is muted
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume 0

        player.setVolume(75); // Changing volume while muted
        assertEquals(75, player.getVolume()); // Internal volume changes
        assertEquals(0, player.getEffectiveVolume()); // Effective volume still 0

        player.unmute(); // Player is unmuted
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Effective volume equals internal volume
    }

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        Playlist playlist = new Playlist();
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());  // Position should remain the same

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());   // Position should reset to zero
    }

    @Test
    public void testTickClamping() {
        player.play();
        player.tick(1500L);  // Beyond track duration
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());  // Clamps at track duration

        player.tick(1000L);  // Another tick after stop should do nothing
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-1L);   // Before track start
        assertEquals(0L, player.getPositionMs());

        player.seek(1500L); // Within track duration
        assertEquals(1500L, player.getPositionMs());

        player.seek(2001L); // Beyond track duration
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());  // Next fails at last track

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());  // Previous fails at first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(-1);   // Below lower bound
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(150);  // Above upper bound
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    // Nested classes for testing purposes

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

    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new java.util.ArrayList<>();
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
            return new java.util.ArrayList<>(tracks);
        }
    }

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
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume level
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
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(targetMs, duration));
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(positionMs + deltaMs);
                if (newPosition == getDurationMs()) {
                    stop();
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100));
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
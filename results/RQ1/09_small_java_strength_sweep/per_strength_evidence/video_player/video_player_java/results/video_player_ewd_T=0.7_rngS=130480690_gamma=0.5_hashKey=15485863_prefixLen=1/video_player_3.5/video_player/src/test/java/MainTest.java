import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(State.STOPPED, player.getState());
        
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());
        
        player.tick(1000); // Time should not advance while paused
        assertEquals(500, player.getPositionMs());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickWithEndOfTrack() {
        player.play();
        player.tick(1001); // Beyond track1's duration

        assertEquals(State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        
        assertEquals(1000, player.seek(2000)); // Seek beyond duration should clamp
        assertEquals(1000, player.getPositionMs());
        
        assertEquals(500, player.seek(500));   // Valid seek
        assertEquals(500, player.getPositionMs());
        
        assertEquals(0, player.seek(-1));    // Seek below zero should clamp
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationNextPrevious() {
        player.play();

        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState()); // Auto-stops at last track
        assertEquals(-1, player.getCurrentIndex());

        player.previous();
        assertEquals(State.STOPPED, player.getState()); // Previous from first track does nothing
        assertEquals(-1, player.getCurrentIndex());

        player.stop(); // Ensure stopped state
        player.add(track1);
        player.add(track2);
        player.play();

        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());

        player.previous();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(-1);   // Clamps volume below 0
        assertEquals(0, player.getVolume());

        player.setVolume(110);  // Clamps volume above 100
        assertEquals(100, player.getVolume());

        player.setVolume(50);   // Normal volume set
        assertEquals(50, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    // Nested classes from Main.java to maintain the single-file constraint

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs >= 0 ? durationMs : 0;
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
            return null;
        }

        List<MediaTrack> all() {
            return new java.util.ArrayList<>(tracks);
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
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // default volume level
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
            currentIndex = -1;
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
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
                return true;
            } else {
                stop();
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                return true;
            } else {
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(positionMs + deltaMs);
                if (newPosition == getDurationMs()) {
                    if (!next()) {
                        stop();
                    }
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

        void add(MediaTrack track) {
            playlist.add(track);
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
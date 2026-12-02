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
    private MediaTrack track3;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 1500L);
        track3 = new MediaTrack("t3", "Demo Track 3", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(State.STOPPED, player.getState());
        
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());
        
        player.tick(500L); // Time should not advance when paused
        assertEquals(500L, player.getPositionMs());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickEndOfTrack() {
        player.play();
        player.tick(1100L); // Beyond the end of the first track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs()); // Clamps at the end
        assertEquals(1, player.getCurrentIndex()); // Auto-navigates to the next track
        assertEquals(1L, player.all().size());
    }

    @Test
    public void testSeekNavigationBounds() {
        player.play();
        
        player.seek(1100L); // Beyond the end
        assertEquals(1000L, player.getPositionMs()); // Clamps at the end
        
        player.seek(-1L); // Before the start
        assertEquals(0L, player.getPositionMs()); // Clamps at the start
        
        player.tick(100L); // Move to 100ms into the first track
        assertEquals(1L, player.all().size());
        
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1L, player.all().size());
        
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
        
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1L, player.all().size());
        
        assertFalse(player.previous());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume()); // Default volume
        assertFalse(player.isMuted());
        
        player.setVolume(110); // Above maximum
        assertEquals(100, player.getVolume()); // Clamps at the max
        
        player.setVolume(-1); // Below minimum
        assertEquals(0, player.getVolume()); // Clamps at the min
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume becomes 0
        
        player.setVolume(50);
        assertEquals(50, player.getVolume()); // Internal volume changes
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume still 0
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Effective volume equals internal volume
        
        player.setVolume(100);
        assertEquals(100, player.getVolume()); // Internal volume changes
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume becomes 0 again
    }

    static class MediaTrack extends Main.MediaTrack {
        public MediaTrack(String id, String title, long durationMs) {
            super(id, title, durationMs);
        }
    }

    static class Playlist extends Main.Playlist {
        public Playlist() {
            super();
        }

        public List<Main.MediaTrack> all() {
            return super.all();
        }
    }

    static class Player extends Main.Player {
        public Player(Main.Playlist playlist) {
            super(playlist);
        }

        public List<Main.MediaTrack> all() {
            return getPlaylist().all();
        }

        private Main.Playlist getPlaylist() {
            return playlist;
        }
    }

    static enum State extends Main.State {
    }
}
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        
        player.tick(3000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.seek(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        player.seek(5000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t2", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next());
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t2", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t2", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        player.setVolume(105);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        
        player.setVolume(-5);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(30);
        assertEquals(false, player.isMuted());
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());
    }

    @Test
    void testMainMethod() {
        // This test just ensures that Main.main can execute without exceptions.
        Main.main(new String[]{});
        assertTrue(true); // Placeholder assertion
    }
}
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(Main.Player.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        
        player.tick(2000);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs()); // track duration
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);
        
        player.play();
        player.seek(-1);
        assertEquals(0, player.getPositionMs()); // clamp to start

        player.seek(1500);
        assertEquals(1500, player.getPositionMs()); // within bounds

        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // clamp to end
        assertEquals(Main.Player.State.STOPPED, player.getState());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // reset position on next track

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // reset position on prev track

        assertFalse(player.previous()); // cannot go before first track

        assertFalse(player.next());
        assertFalse(player.next()); // cannot go beyond last track

        assertEquals(Main.Player.State.STOPPED, player.getState()); // stopped on invalid navigation
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        
        player.setVolume(0);
        assertEquals(0, player.getVolume());
        
        player.setVolume(1);
        assertEquals(1, player.getVolume());
        
        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(1, player.getEffectiveVolume());
        
        player.setVolume(75);
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}
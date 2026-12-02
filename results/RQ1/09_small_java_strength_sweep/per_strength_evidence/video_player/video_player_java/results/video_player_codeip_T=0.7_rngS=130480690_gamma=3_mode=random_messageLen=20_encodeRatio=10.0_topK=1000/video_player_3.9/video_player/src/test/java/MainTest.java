import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Simulate time passage
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Advance to the next track
        player.tick(1000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Unpause the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Seek within current track
        player.seek(1000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Advance to the next track again
        player.tick(1000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1, player.getCurrentIndex());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getCurrentPosition());
    }

    @Test
    void testSeekAndClamping() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track", 2000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seeking within track
        assertEquals(0, player.seek(500));
        assertEquals(500, player.getCurrentPosition());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seeking to the beginning
        assertEquals(0, player.seek(0));
        assertEquals(0, player.getCurrentPosition());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seeking to the end and beyond
        assertEquals(1000, player.seek(1000));
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(1, player.getCurrentIndex());

        // Seeking within next track
        assertEquals(0, player.seek(1000));
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(1, player.getCurrentIndex());

        // Seeking to the end and beyond
        assertEquals(2000, player.seek(2000));
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testPlaylistNavigation() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track", 2000));
        playlist.add(new Main.MediaTrack("t3", "Demo Track", 3000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Advance to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());

        // Advance to the next track again
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2, player.getCurrentIndex());

        // Try to go to the next track, expect to stop
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(1, player.getCurrentIndex());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getCurrentPosition());

        // Go to the previous track again
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getCurrentPosition());

        // Try to go to the previous track, expect to stop
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track", 2000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getCurrentPosition());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player, effective volume should become 0
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(50, player.getVolume()); // Physical volume is unchanged when muted

        // Unmute player, effective volume should become 50
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume()); // Physical volume is unchanged after unmuting

        // Increase volume beyond 100, effective volume should cap at 100
        player.setVolume(110);
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        assertEquals(100, player.getVolume()); // Physical volume is capped at 100

        // Decrease volume below 0, effective volume should cap at 0 when unmuted
        player.setVolume(-10);
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getVolume()); // Physical volume is capped at 0 when unmuted

        // Mute player, effective volume should remain 0 regardless of physical volume
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getVolume()); // Physical volume is unchanged when muted, effective volume is 0 when muted

        // Increase volume while muted, effective volume remains 0 when muted, volume is stored correctly
        player.setVolume(90);
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(90, player.getVolume()); // Physical volume is stored correctly, effective volume is 0 when muted

        // Unmute and verify volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(90, player.getEffectiveVolume());
        assertEquals(90, player.getVolume()); // Physical volume is restored after unmuting
    }

}
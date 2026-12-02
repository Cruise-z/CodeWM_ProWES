import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Advance the player position by 500ms
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(500, player.getPositionMs());

        // Advance the player position beyond the end of the track
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());

        // Attempt to advance while STOPPED has no effect
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        // Seek to 500ms
        long seekPos = player.seek(500);
        assertEquals(500, seekPos);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(seekPos, player.getPositionMs());

        // Play and then seek beyond the end of the track
        player.play();
        seekPos = player.seek(1100);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, seekPos);
        assertEquals(seekPos, player.getPositionMs());

        // Seek to 700ms
        player.play();
        seekPos = player.seek(700);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(seekPos, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to move to the next track again, expecting failure and STOPPED state
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to move to the previous track again, expecting failure and STOPPED state
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute and unmute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within range
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Attempt to set volume below range
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Attempt to set volume above range
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testPlaylistOperations() {
        Main.Playlist playlist = new Main.Playlist();

        // Check initial state of empty playlist
        assertEquals(0, playlist.size());
        assertTrue(playlist.all().isEmpty());
        assertThrows(IndexOutOfBoundsException.class, () -> playlist.get(0));
        assertThrows(IllegalArgumentException.class, () -> playlist.add(null));

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Check playlist size and contents
        assertEquals(2, playlist.size());
        assertEquals(List.of(track1, track2), playlist.all());
        assertEquals(track1, playlist.get(0));
        assertEquals(track2, playlist.get(1));

        // Attempt to get track out of bounds
        assertThrows(IndexOutOfBoundsException.class, () -> playlist.get(2));
    }
}
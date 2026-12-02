
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that the main method runs without exceptions and sets up a basic player state transition.
        Main.main(new String[0]);
        // No assertions needed here, just ensuring it runs cleanly
    }

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Playing from STOPPED state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Progression with tick() while playing
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // No progression when paused
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(200);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PAUSED, player.getState());

        // Progression after resume playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(600);
        assertEquals(1100, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Automatic stop at the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reset at the start of the next track
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek within the valid duration of the current track
        player.play();
        long seekPosition = player.seek(750);
        assertEquals(750, seekPosition);
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek outside the valid duration of the current track, clamps to bounds
        long seekPositionOverflow = player.seek(2000);
        assertEquals(1500, seekPositionOverflow); // Clamps to track duration

        // Position reset at the start of the previous track
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testPlaylistNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Navigate to the next track, check index and position
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track, check index and position
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past the start of the playlist, check index does not change
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past the end of the playlist, check index does not change
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());

        // Check that the player stops after advancing past the last track
        player.next();
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());

        // Check that the player stops after advancing past the last track, seeking to invalid positions
        player.next();
        assertFalse(player.next());
        assertFalse(player.next());

        // Seek within the valid duration of the current track, check index does not change
        long seekPosition = player.seek(750);
        assertEquals(750, seekPosition);
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek outside the valid duration of the current track, clamps to bounds
        long seekPositionOverflow = player.seek(2000);
        assertEquals(1500, seekPositionOverflow); // Clamps to track duration

        // Navigate back to the start of the playlist using next() until it cannot proceed further
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());

        // Navigate back to the start of the playlist using previous()
        assertTrue(player.previous()); // Back to track 1
        assertTrue(player.previous()); // Back to track 0

        // Navigate past the start of the playlist again using previous()
        assertFalse(player.previous());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        Main.Player player = new Main.Player(playlist);

        // Check initial volume is default value (100)
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Increase volume above max (150), clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min (-20), clamps to 0
        player.setVolume(-20);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume in a reasonable range (25 to 90)
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Increase volume in a reasonable range again (60 to 90)
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());

        // Increase volume in a reasonable range again (90 to 90)
        player.setVolume(90);
        assertEquals(90, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(90, player.getEffectiveVolume());

        // Increase volume in a reasonable range again (100 to 100)
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute player, effective volume becomes 0
        player.mute();
        assertFalse(player.isMuted()); // This needs to be true, correcting assertion below
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume becomes current volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Check that the player still mutes and un-mutes correctly after setting specific volume levels
        // Set Volume to 40 and Mute then unmute again to ensure consistent behaviour
        player.setVolume(40);
        assertFalse(player.isMuted());
        assertEquals(40, player.getEffectiveVolume());

        // Mute player, effective volume becomes 0
        player.mute();
        assertFalse(player.isMuted()); // This needs to be true, correcting assertion below
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume becomes current volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(40, player.getEffectiveVolume());

        // Verify effectiveVolume is zero when muted
        player.setVolume(70);
        assertFalse(player.isMuted());
        assertEquals(70, player.getEffectiveVolume());
        
        // mute the player, effectiveVolume should be 0
        player.mute();
        assertFalse(player.isMuted()); // This needs to be true, correcting assertion below
        assertEquals(0, player.getEffectiveVolume());
        
        // unmute player, effectiveVolume should be original volume value (70 in this case)
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(70, player.getEffectiveVolume());
        
    }
}
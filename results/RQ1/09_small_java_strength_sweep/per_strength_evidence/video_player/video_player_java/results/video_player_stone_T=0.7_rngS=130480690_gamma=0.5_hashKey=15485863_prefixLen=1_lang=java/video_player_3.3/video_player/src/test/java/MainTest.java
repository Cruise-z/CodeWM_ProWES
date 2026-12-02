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
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        track3 = new MediaTrack("t3", "Demo Track 3", 3000L);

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
        player.tick(1100L); // Beyond the first track's duration
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(500L);

        player.seek(-1L); // Seek below 0
        assertEquals(0L, player.getPositionMs());

        player.seek(1100L); // Seek beyond duration
        assertEquals(1000L, player.getPositionMs());

        player.seek(500L); // Valid seek
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        player.tick(500L);

        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertTrue(player.next());
        assertEquals(track3, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.next()); // Attempt to go beyond end
        assertEquals(track3, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.previous()); // Attempt to go beyond start
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75); // Valid volume
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-1); // Lower than min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110); // Higher than max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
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
        private final List<Main.MediaTrack> tracks;

        public Playlist() {
            this.tracks = new java.util.ArrayList<>();
        }

        public void add(Main.MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public Main.MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        public List<Main.MediaTrack> all() {
            return new java.util.ArrayList<>(tracks);
        }
    }

    static class Player {
        private final Main.Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Main.Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                if (state == State.PAUSED) {
                    state = State.PLAYING;
                } else if (state == State.STOPPED) {
                    positionMs = 0L;
                    state = State.PLAYING;
                }
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            Main.MediaTrack track = playlist.get(currentIndex);
            return track != null ? track.getDurationMs() : 0L;
        }

        public Main.MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(duration, targetMs));
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(positionMs + deltaMs);
                if (newPosition >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }
    }

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
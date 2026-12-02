// src/test/java/MainTest.java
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
        track2 = new MediaTrack("t2", "Second Track", 1500L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    void testPlayAndTick() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.tick(600L); // This should advance the position past the track's end
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    void testSeekClamping() {
        player.play();
        
        player.seek(-1L); // Seeking to a negative position
        assertEquals(0L, player.getPositionMs());
        
        player.tick(500L); // Move forward to halfway
        player.seek(1100L); // Seeking past the track's end
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testNavigationBounds() {
        player.play();
        
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        
        assertFalse(player.next()); // Attempting to navigate to the next track beyond bounds
        assertEquals(State.STOPPED, player.getState());

        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        
        player.previous();
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        player.setVolume(-1);
        assertEquals(0, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());

        assertTrue(player.isMuted());
        player.unmute();
        assertFalse(player.isMuted());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs > 0 ? durationMs : 0L;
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

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist != null ? playlist : new Playlist();
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100;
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
            positionMs = 0L;
            currentIndex = -1;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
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
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(duration, targetMs));
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                play();
                return true;
            } else {
                currentIndex = -1;
                state = State.STOPPED;
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                play();
                return true;
            } else if (currentIndex == 0) {
                currentIndex = -1;
                state = State.STOPPED;
                return true;
            } else {
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING && currentIndex >= 0 && currentIndex < playlist.size()) {
                long newPosition = seek(getPositionMs() + deltaMs);
                if (newPosition == getDurationMs()) {
                    stop();
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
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

        enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }
    }
}
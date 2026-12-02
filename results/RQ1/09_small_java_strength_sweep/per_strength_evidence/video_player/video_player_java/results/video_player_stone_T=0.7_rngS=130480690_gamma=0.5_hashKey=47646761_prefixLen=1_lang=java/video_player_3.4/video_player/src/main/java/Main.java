import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist and add tracks
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 6000);
        MediaTrack track3 = new MediaTrack("t3", "Demo Track 3", 7000);

        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        // Create a player with the playlist
        Player player = new Player(playlist);

        // Demonstrate player functionality
        player.play();
        player.tick(4000);  // Move to 4000ms into the current track
        System.out.println(player.getEffectiveVolume());  // Should be 50 (default)
        System.out.println(player.getDurationMs());  // Should be 5000
        System.out.println(player.getPositionMs());  // Should be 4000

        player.seek(6000);  // Seek beyond track duration, should clamp to 5000
        System.out.println(player.getPositionMs());  // Should be 5000

        player.next();  // Move to the next track
        System.out.println(player.getCurrentTrack().getTitle());  // Should be "Demo Track 2"
        System.out.println(player.getDurationMs());  // Should be 6000

        player.pause();
        System.out.println(player.getState());  // Should be PAUSED

        player.setVolume(75);
        System.out.println(player.getEffectiveVolume());  // Should be 75

        player.mute();
        System.out.println(player.getEffectiveVolume());  // Should be 0

        player.unmute();
        System.out.println(player.getEffectiveVolume());  // Should be 75

        player.stop();
        System.out.println(player.getState());  // Should be STOPPED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs);  // Ensure duration is non-negative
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

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t != null) {
                tracks.add(t);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            nowMs += Math.max(0, deltaMs);  // Ensure delta is non-negative
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50;  // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0 && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0;
            currentIndex = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return (currentTrack != null) ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            return (currentIndex >= 0 && currentIndex < playlist.size()) ? playlist.get(currentIndex) : null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                positionMs = Math.min(Math.max(0, targetMs), currentTrack.getDurationMs());
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                MediaTrack currentTrack = getCurrentTrack();
                if (currentTrack != null && positionMs >= currentTrack.getDurationMs()) {
                    positionMs = 0;
                    if (!next()) {
                        state = State.STOPPED;
                    }
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(0, v), 100);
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

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
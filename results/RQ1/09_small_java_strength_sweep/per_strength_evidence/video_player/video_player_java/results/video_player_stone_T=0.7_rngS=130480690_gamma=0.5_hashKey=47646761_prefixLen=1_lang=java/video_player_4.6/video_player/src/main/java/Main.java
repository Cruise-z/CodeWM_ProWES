import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Create playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks to playlist
        MediaTrack track1 = new MediaTrack("t1", "Demo 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo 2", 2000);
        MediaTrack track3 = new MediaTrack("t3", "Demo 3", 1500);

        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        // Create player with the playlist
        Player player = new Player(playlist);

        // Demonstrate player functionality
        player.play();
        player.tick(500);
        System.out.println("Position after 500ms: " + player.getPositionMs());

        player.seek(1200);
        System.out.println("Position after seeking to 1200ms: " + player.getPositionMs());

        player.pause();
        System.out.println("State after pause: " + player.getState());
        player.tick(400);
        System.out.println("Position after pausing and trying to tick 400ms: " + player.getPositionMs());

        player.setVolume(75);
        System.out.println("Volume set to 75: " + player.getVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.mute();
        System.out.println("State after muted: Is volume effective 0? " + (player.getEffectiveVolume() == 0));

        player.unmute();
        System.out.println("State after unmuted: Volume restored to " + player.getVolume());
    }

    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(durationMs, 0);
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

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t != null) {
                this.tracks.add(t);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < size()) {
                return tracks.get(idx);
            }
            return null;
        }

        public List<MediaTrack> all() {
            return Collections.unmodifiableList(tracks);
        }
    }

    public static class DeterministicClock {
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
            if (deltaMs >= 0) {
                this.nowMs += deltaMs;
            }
            return nowMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50;
            this.muted = false;
            if (!pl.all().isEmpty()) {
                this.currentIndex = 0;
            }
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (state == State.PAUSED || state == State.STOPPED) {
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
            if (playlist != null && !playlist.all().isEmpty()) {
                currentIndex = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                return currentTrack.getDurationMs();
            }
            return 0;
        }

        public MediaTrack getCurrentTrack() {
            if (playlist != null && currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (getCurrentTrack() != null) {
                positionMs = Math.min(Math.max(targetMs, 0), getCurrentTrack().getDurationMs());
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0;
                state = State.PAUSED;
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0;
                state = State.PAUSED;
                return true;
            }
            stop();
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                if (getCurrentTrack() != null && positionMs >= getCurrentTrack().getDurationMs()) {
                    next();
                    if (getCurrentTrack() == null) {
                        stop();
                    } else {
                        state = State.PAUSED;
                    }
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.min(Math.max(v, 0), 100);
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
            return muted ? 0 : volume;
        }
    }

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
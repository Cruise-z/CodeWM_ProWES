import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack t1 = new MediaTrack("t1", "Demo Track 1", 5000);
        MediaTrack t2 = new MediaTrack("t2", "Demo Track 2", 6000);
        MediaTrack t3 = new MediaTrack("t3", "Demo Track 3", 4000);

        Playlist playlist = new Playlist();
        playlist.add(t1);
        playlist.add(t2);
        playlist.add(t3);

        Player player = new Player(playlist);
        DeterministicClock clock = new DeterministicClock();

        // Demo play sequence
        player.play();
        clock.advance(4000);
        player.tick(clock.now());
        System.out.println("Current Position: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        clock.advance(2000);
        player.tick(clock.now());
        System.out.println("Current Position: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        player.pause();
        clock.advance(4000);
        player.tick(clock.now());
        System.out.println("Current Position: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        player.play();
        clock.advance(4000);
        player.tick(clock.now());
        System.out.println("Current Position: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        player.seek(4000);
        System.out.println("Current Position after seek: " + player.getPositionMs());

        player.next();
        System.out.println("Current Position after next: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        player.seek(7500);
        System.out.println("Current Position after seek: " + player.getPositionMs());

        player.previous();
        System.out.println("Current Position after previous: " + player.getPositionMs() + ", Track: " + player.getCurrentIndex());

        player.setVolume(75);
        System.out.println("Volume: " + player.getVolume());
        System.out.println("Effective Volume: " + player.getEffectiveVolume());

        player.mute();
        System.out.println("Is Muted: " + player.isMuted());
        System.out.println("Effective Volume: " + player.getEffectiveVolume());
    }

    static class MediaTrack {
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
            nowMs += Math.max(deltaMs, 0);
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
            this.volume = 50;
            this.muted = false;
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
            if (state != State.STOPPED) {
                state = State.STOPPED;
                positionMs = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                positionMs = Math.min(Math.max(targetMs, 0), currentTrack.getDurationMs());
            } else {
                positionMs = 0;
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
                MediaTrack currentTrack = getCurrentTrack();
                if (currentTrack != null && positionMs >= currentTrack.getDurationMs()) {
                    next();
                    if (getCurrentTrack() != null) {
                        play();
                    } else {
                        stop();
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

    static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}
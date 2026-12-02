import java.util.ArrayList;
import java.util.List;

public class Main {
    public static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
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

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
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
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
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
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && currentIndex == -1) {
                currentIndex = 0;
                positionMs = 0;
            }
            if (currentIndex != -1) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentIndex != -1) {
                state = State.STOPPED;
                currentIndex = -1;
                positionMs = 0;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0;
            }
            return playlist.get(currentIndex).getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex == -1) {
                return 0;
            }
            long duration = getDurationMs();
            if (targetMs < 0) {
                targetMs = 0;
            } else if (targetMs > duration) {
                targetMs = duration;
            }
            positionMs = targetMs;
            if (targetMs == duration) {
                stop();
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                stop();
                return false;
            }
            currentIndex++;
            positionMs = 0;
            if (state == State.PLAYING) {
                play();
            }
            return true;
        }

        public boolean previous() {
            if (currentIndex == -1 || currentIndex <= 0) {
                stop();
                return false;
            }
            currentIndex--;
            positionMs = 0;
            if (state == State.PLAYING) {
                play();
            }
            return true;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0;
            } else if (v > 100) {
                v = 100;
            }
            volume = v;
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

    public static enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        System.out.println("Current position after tick(500): " + player.getPositionMs());
        System.out.println("Current state: " + player.getState());

        player.seek(1500);
        System.out.println("Current position after seek(1500): " + player.getPositionMs());
        System.out.println("Current state: " + player.getState());

        player.next();
        System.out.println("Current position after next(): " + player.getPositionMs());
        System.out.println("Current state: " + player.getState());

        player.stop();
        System.out.println("Current position after stop(): " + player.getPositionMs());
        System.out.println("Current state: " + player.getState());

        player.setVolume(75);
        System.out.println("Volume after setVolume(75): " + player.getVolume());
        System.out.println("Effective Volume: " + player.getEffectiveVolume());

        player.mute();
        System.out.println("Is Muted: " + player.isMuted());
        System.out.println("Effective Volume after mute(): " + player.getEffectiveVolume());
    }
}
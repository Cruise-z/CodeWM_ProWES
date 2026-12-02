import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Third tick: second task starts
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: second task progress 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: second task progress 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: second task progress 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: second task progress 100, COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///path"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("example.com"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://.example.com"));
        assertFalse(Main.isValidUrl("http://example./path"));
        assertFalse(Main.isValidUrl("http://example.com/path?query"));
        assertFalse(Main.isValidUrl("http://example.com/path#fragment"));
        assertFalse(Main.isValidUrl("http://example.com/path?query#fragment"));
        assertFalse(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?a=b&c=d"));
        assertTrue(Main.isValidUrl("https://example.co.uk/path/to/resource?a=b&c=d"));
        assertTrue(Main.isValidUrl("http://sub.domain.example.com/path/to/resource?a=b&c=d"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource/"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource/?a=b&c=d"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource/#fragment"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource/?a=b&c=d#fragment"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?a=b&c=d&a=e&f=g"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?a=b&c=d&a=e&f=g&h=i&j=k"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?a=b&c=d&a=e&f=g&h=i&j=k&l=m&n=o&p=q&r=s&t=u&v=w&x=y&z=a&aa=b&bb=c&cc=d&dd=e&ee=f&ff=g&gg=h&hh=i&ii=j&jj=k&kk=l&ll=m&mm=n&nn=o&oo=p&pp=q&qq=r&rr=s&ss=t&uu=v&vv=w&ww=x&xx=y&yy=z&zz=a&aaa=b&bbb=c&ccc=d&ddd=e&eee=f&fff=g&ggg=h&hhh=i&iii=j&jjj=k&kkk=l&lll=m&mmm=n&nnn=o&ooo=p&ppp=q&qqq=r&rrr=s&sss=t&uuu=v&vvv=w&www=x&xxx=y&yyy=z&zzz=a&aaaa=b&bbbb=c&cccc=d&dddd=e&eeee=f&ffff=g&gggg=h&hhhh=i&iiii=j&jjjj=k&kkkk=l&llll=m&mmmm=n&nnnn=o&oooo=p&pppp=q&qqqq=r&rrrr=s&ssss=t&uuuu=v&vvvv=w&wwww=x&xxxx=y&yyyy=z&zzzz=a&abc=xyz"));
    }
}
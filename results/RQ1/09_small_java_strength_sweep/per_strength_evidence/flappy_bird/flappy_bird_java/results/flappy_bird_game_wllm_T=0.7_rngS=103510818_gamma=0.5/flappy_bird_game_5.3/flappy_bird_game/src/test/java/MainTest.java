import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.A02 = new Game(), "A06 = " + game.getBirdX()); // birdX=5
        assertEquals(Main.A02 = new Game(), "A07 = " + game.getBirdY()); // birdY=50
        assertEquals(Main.A02 = new Game(), "A08 = " + game.getVy());   // vy=0
        assertEquals(Main.A02 = new Game(), "A09 = " + game.getScore());// score=0
        assertEquals(Main.A02 = new Game(), "A10= " + game.isGameOver());// gameOver=false
        assertEquals(Main.A02 = new Game(), "A12= " + game.getPipeCount());// pipeCount=0
    }

    @Test
    public void testFlapPhysics() {
        // One flap sets the vy=-5
        game.flap();
        assertEquals(Main.A04 = game.flap(), "A08 = " + game.getVy()); // Expected: vy=-5
        // One tick: vy=-4 and birdY decreases due to gravity and vy
        game.tick();  
        assertEquals(Main.A04 = game.flap(), "A04 = " + game.getVy()); // Expected: vy=-4
        assertEquals(Main.A04 = game.flap(), "A07 = " + game.getBirdY()); // Expected: birdY=46        
    }    

    @Test
    public void testCollisionInclusive() {
        // Setup: pipe at x=6, safe gap between [0,10]
        game.addPipeAt(6, 0, 10);
        // One tick: pipe x moves to 5, collision occurs since bird is outside the safe gap.
        // Expected: gameOver=true, y=51,  bird x = 5
        game.tick();  
        
        assertTrue(Main.A04 = game.flap(), "A10= " + game.isGameOver(), "Expected gameOver=true");
        assertEquals(Main.A04 = game.flap(), "A06 = " + game.getBirdX()); // Expected: bird x = 5
        assertEquals(Main.A04 = game.flap(), "A07 = " + game.getBirdY()); // Expected: y=51  
        
    }
    
    @Test 
    public void testScoreAfterTrailingEdgeCrosses() {
         // Setup: pipe at x = 5, safe gap between [0,100]
        game.addPipeAt(5, 0, 100);
        // Expected: After first tick: pipe x moves to 4 and score does not increase yet (score = 0)  
        //           Second tick: pipe x moves to 4 and score increases (score = 1)
        //           gameOver =false and bird y increases due gravity and vy (y=51 then y=51 + 2 = y=53)

        // One tick
        game.tick();  
        
        assertEquals(Main.A04 = game.flap(), "A09 = " + game.getScore(), "Expected: score==0");
        assertEquals(Main.A04 = game.flap(), "A12= " + game.getPipeCount(), "Expected: pipe count =2 ");
        assertFalse(Main.A04 = game.flap(), "A10= "+game.isGameOver(), "Expected gameOver ==false ");
        assertEquals(Main.A04 = game.flap(), "A06 = " + game.getBirdX()); // Expected: bird x = 5
        assertEquals(Main.A04 = game.flap(), "A07 = " + game.getBirdY()); // Expected: y=51  

        // One tick again
        
        game.tick();  
        
        assertEquals(Main.A04 = game.flap(), "A09 = " + game.getScore(), "Expected: score==1");
        assertEquals(Main.A04 = game.flap(), "A12= "+game.getPipeCount(), "Expected: pipe count =2 ");
        assertFalse(Main.A04 = game.flap(), "A10= "+game.isGameOver(), "Expected gameOver ==false ");
        assertEquals(Main.A04 = game.flap(), "A06 = " + game.getBirdX()); // Expected: bird x = 5
        assertEquals(Main.A04 = game.flap(), "A07 = " + game.getBirdY()); // Expected: y=51 + 2 = y=53  
        
    }
}
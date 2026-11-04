import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Test that the game has required components
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests core collision rule: player takes damage when hit by bullet.
     * This verifies one small core rule.
     */
    @Test
    public void testPlayerTakesDamageWhenHitByBullet() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Create a bullet that will hit the player
        Bullet bullet = new Bullet(player.getX() - 10, player.getY());
        
        // Add the bullet to the game's bullets array
        Bullet[] originalBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[originalBullets.length + 1];
        System.arraycopy(originalBullets, 0, newBullets, 0, originalBullets.length);
        newBullets[originalBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Manually trigger collision detection
        game.checkCollisions();
        
        // Verify player took damage
        assertTrue(player.getHealth() < initialHealth, "Player should take damage when hit by bullet");
    }

    /**
     * Tests core rule: bullet removal after hitting an enemy.
     * This verifies another small core rule.
     */
    @Test
    public void testBulletRemovedAfterHittingEnemy() {
        // Create a game instance
        Game game = new Game();
        
        // Get the first enemy tank
        Tank enemy = game.getEnemies()[0];
        
        // Store initial bullet count
        int initialBulletCount = game.getBullets().length;
        
        // Create a bullet that will hit the enemy
        Bullet bullet = new Bullet(enemy.getX() - 10, enemy.getY());
        
        // Add the bullet to the game's bullets array
        Bullet[] originalBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[originalBullets.length + 1];
        System.arraycopy(originalBullets, 0, newBullets, 0, originalBullets.length);
        newBullets[originalBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Manually trigger collision detection
        game.checkCollisions();
        
        // Verify bullet was removed
        assertEquals(initialBulletCount, game.getBullets().length, 
                     "Bullet should be removed after hitting an enemy");
    }

    /**
     * Tests core rule: score increases over time.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreIncreasesOverTime() {
        // Create a game instance
        Game game = new Game();
        
        // Get the score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Call update score method directly
        scoreBoard.updateScore();
        
        // Verify score increased
        assertTrue(scoreBoard.getScore() > initialScore, "Score should increase over time");
    }
}
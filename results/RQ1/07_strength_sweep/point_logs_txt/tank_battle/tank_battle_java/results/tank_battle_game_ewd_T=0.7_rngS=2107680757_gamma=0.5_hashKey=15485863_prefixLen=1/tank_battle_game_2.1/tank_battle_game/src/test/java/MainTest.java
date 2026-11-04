/**
 * Protocol test for the Tank Game application.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this verifies the basic runtime wiring
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that player tank is created
        assert game.getPlayer() != null : "Player tank should be initialized";
        
        // Verify that enemies are created
        assert game.getEnemies() != null : "Enemies array should be initialized";
        assert game.getEnemies().length == 3 : "Should have 3 enemies";
        
        // Verify that bullets array is created
        assert game.getBullets() != null : "Bullets array should be initialized";
        
        // Verify that map is created
        assert game.getMap() != null : "Map should be initialized";
        
        // Verify that collision detector is created
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        
        // Verify that score board is created
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests one small core rule - collision detection between bullet and tank.
     */
    public void testBulletTankCollisionDetection() {
        // Create game components
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create a player tank at position (100, 100)
        Tank player = new Tank(100, 100, 10);
        
        // Create an enemy tank at position (150, 150)
        Tank enemy = new Tank(150, 150, 10);
        
        // Create a bullet at position (120, 120) - should collide with player
        Bullet bullet = new Bullet(120, 120);
        
        // Create bullets array with our bullet
        Bullet[] bullets = new Bullet[100];
        bullets[0] = bullet;
        
        // Create enemies array with our enemy
        Tank[] enemies = new Tank[3];
        enemies[0] = enemy;
        
        // Test collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that collision occurred and player health decreased
        assert player.getHealth() == 9 : "Player health should decrease by 1 due to collision";
        
        // Verify that bullet was removed
        assert bullets[0] == null : "Bullet should be removed after collision";
        
        // Create another bullet that should collide with enemy
        Bullet bullet2 = new Bullet(160, 160);
        bullets[1] = bullet2;
        
        // Test collision detection again
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that collision occurred and enemy health decreased
        assert enemy.getHealth() == 9 : "Enemy health should decrease by 1 due to collision";
        
        // Verify that bullet was removed
        assert bullets[1] == null : "Bullet should be removed after collision";
    }
}
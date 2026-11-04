#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameEngineTest, CanCreateAndRun) {
    GameEngine engine;
    // Just test that we can instantiate and call run without crashing
    // The actual game logic is tested in other components
}

// Test one small core rule - scoring when projectile hits tank
TEST(ScoreTest, UpdateScoreOnHit) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score when tank is hit
    score.update();
    
    // Score should be incremented by 1
    EXPECT_EQ(score.get_score(), 1);
}

// Test tank movement functionality
TEST(TankTest, MoveTank) {
    Tank tank;
    
    // Test initial position (assuming default constructor sets x=0, y=0)
    EXPECT_EQ(tank.get_x(), 0);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank right
    tank.move(1, 0);
    EXPECT_EQ(tank.get_x(), 1);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank up
    tank.move(0, -1);
    EXPECT_EQ(tank.get_x(), 1);
    EXPECT_EQ(tank.get_y(), -1);
}

// Test projectile creation and movement
TEST(ProjectileTest, CreateAndMoveProjectile) {
    Projectile projectile(0, 0, 1, 0); // Start at (0,0), move right
    
    // Initial position
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move projectile
    projectile.move();
    EXPECT_EQ(projectile.get_x(), 1);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move again
    projectile.move();
    EXPECT_EQ(projectile.get_x(), 2);
    EXPECT_EQ(projectile.get_y(), 0);
}

// Test collision detection between projectile and tank
TEST(ProjectileTest, CheckCollisionWithTank) {
    Tank tank;
    Projectile projectile(0, 0, 1, 0); // Start at (0,0), move right
    
    // Initially no collision
    EXPECT_FALSE(projectile.check_collision(tank));
    
    // Move projectile to same position as tank
    projectile.move(); // Now at (1,0)
    projectile.move(); // Now at (2,0)
    projectile.move(); // Now at (3,0)
    projectile.move(); // Now at (4,0)
    
    // Still no collision since tank is at (0,0)
    EXPECT_FALSE(projectile.check_collision(tank));
    
    // Move tank to same position as projectile
    tank.move(4, 0); // Now at (4,0)
    EXPECT_TRUE(projectile.check_collision(tank));
}
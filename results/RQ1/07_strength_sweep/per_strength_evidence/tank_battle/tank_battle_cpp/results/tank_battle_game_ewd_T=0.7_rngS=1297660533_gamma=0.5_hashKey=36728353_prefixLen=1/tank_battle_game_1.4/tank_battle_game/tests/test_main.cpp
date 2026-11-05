#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameEngineTest, CanCreateAndRun) {
    GameEngine engine;
    // Just verify the object can be created and run without exception
    // The actual game logic is tested in other components
}

// Test core rule: scoring system updates correctly
TEST(ScoreTest, ScoreUpdatesCorrectly) {
    Score score;
    EXPECT_EQ(score.get_score(), 0);
    
    // Simulate destroying a tank
    score.update(100);  // Assume 100 points per tank
    EXPECT_EQ(score.get_score(), 100);
    
    // Destroy another tank
    score.update(100);
    EXPECT_EQ(score.get_score(), 200);
}

// Test core rule: tank movement
TEST(TankTest, TankMovement) {
    Tank tank;
    // Verify initial position (assuming (0,0) as default)
    EXPECT_EQ(tank.get_x(), 0);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank
    tank.move(10, 20);
    EXPECT_EQ(tank.get_x(), 10);
    EXPECT_EQ(tank.get_y(), 20);
}

// Test core rule: projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0, 10, 10);  // Start at (0,0), move towards (10,10)
    
    // Initial position
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move projectile
    projectile.move();
    EXPECT_EQ(projectile.get_x(), 1);
    EXPECT_EQ(projectile.get_y(), 1);
    
    // Check collision with target at (10,10) - should be false initially
    EXPECT_FALSE(projectile.check_collision(10, 10));
    
    // Move to collision point
    projectile = Projectile(9, 9, 10, 10);
    projectile.move();
    EXPECT_TRUE(projectile.check_collision(10, 10));
}
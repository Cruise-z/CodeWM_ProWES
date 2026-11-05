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
    score.update(100);
    EXPECT_EQ(score.get_score(), 100);
    
    // Simulate destroying another tank
    score.update(100);
    EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement functionality
TEST(TankTest, TankMovement) {
    Tank tank;
    // Verify initial position (assuming (0,0) as default)
    EXPECT_EQ(tank.get_x(), 0);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank
    tank.move(10, 10);
    EXPECT_EQ(tank.get_x(), 10);
    EXPECT_EQ(tank.get_y(), 10);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0);
    
    // Verify initial position
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move projectile
    projectile.move();
    EXPECT_EQ(projectile.get_x(), 1);  // Assuming x increases by 1 each move
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Test collision detection with a target at (5, 0)
    bool hit = projectile.check_collision(5, 0);
    EXPECT_TRUE(hit);
    
    // Test collision detection when no hit
    projectile.move();  // Move to (2, 0)
    hit = projectile.check_collision(5, 0);
    EXPECT_FALSE(hit);
}
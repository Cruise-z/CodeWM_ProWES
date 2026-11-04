#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameEngineTest, CanCreateAndRun) {
    GameEngine engine;
    // Just verify the object can be created and run without exception
    // The actual game logic is tested in other modules
    EXPECT_NO_THROW(engine.run());
}

// Test core rule: scoring system updates correctly
TEST(ScoreTest, ScoreUpdatesCorrectly) {
    Score score;
    EXPECT_EQ(score.get_score(), 0);
    
    score.update(100);
    EXPECT_EQ(score.get_score(), 100);
    
    score.update(50);
    EXPECT_EQ(score.get_score(), 150);
}

// Test core rule: tank movement
TEST(TankTest, TankMovement) {
    Tank tank;
    EXPECT_EQ(tank.get_position_x(), 0);
    EXPECT_EQ(tank.get_position_y(), 0);
    
    tank.move(10, 20);
    EXPECT_EQ(tank.get_position_x(), 10);
    EXPECT_EQ(tank.get_position_y(), 20);
}

// Test core rule: projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0);
    EXPECT_EQ(projectile.get_position_x(), 0);
    EXPECT_EQ(projectile.get_position_y(), 0);
    
    projectile.move();
    EXPECT_EQ(projectile.get_position_x(), 0);
    EXPECT_EQ(projectile.get_position_y(), 1); // Assuming upward movement
    
    // Test collision detection with a target at the same position
    Tank target(0, 0);
    bool hit = projectile.check_collision(target);
    EXPECT_TRUE(hit);
    
    // Test no collision when target is at different position
    Tank target2(5, 5);
    bool no_hit = projectile.check_collision(target2);
    EXPECT_FALSE(no_hit);
}
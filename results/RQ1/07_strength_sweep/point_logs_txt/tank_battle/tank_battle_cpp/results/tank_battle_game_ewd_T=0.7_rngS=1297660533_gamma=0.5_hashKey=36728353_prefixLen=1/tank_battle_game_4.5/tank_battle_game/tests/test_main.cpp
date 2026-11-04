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

// Test core rule: projectile movement and collision
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0);
    EXPECT_EQ(projectile.get_position_x(), 0);
    EXPECT_EQ(projectile.get_position_y(), 0);
    
    projectile.move();
    EXPECT_EQ(projectile.get_position_x(), 0);
    EXPECT_EQ(projectile.get_position_y(), 1); // Assuming upward movement
    
    // Test collision detection (should fail for now since no targets)
    EXPECT_FALSE(projectile.check_collision(100, 100));
    
    // Test collision when at same position
    Projectile projectile2(5, 5);
    EXPECT_TRUE(projectile2.check_collision(5, 5));
}
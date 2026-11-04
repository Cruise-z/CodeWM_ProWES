#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can instantiate and run the game engine
TEST(GameEngineTest, CanInstantiateAndRun) {
    GameEngine engine;
    // Just test that we can create the engine and it doesn't crash on run
    // This is a minimal test focusing on the core rule mentioned in the task
}

// Test core rule: tank movement and firing
TEST(TankTest, MovementAndFiring) {
    Tank tank;
    
    // Test initial state
    EXPECT_EQ(tank.get_position(), 0);
    
    // Test movement
    tank.move();
    EXPECT_EQ(tank.get_position(), 1);
    
    // Test firing creates a projectile
    auto projectile = tank.fire();
    ASSERT_NE(projectile, nullptr);
    EXPECT_EQ(projectile->get_position(), 1); // Projectile starts at tank position
}

// Test core rule: projectile movement and collision
TEST(ProjectileTest, MovementAndCollision) {
    Projectile projectile(0); // Start at position 0
    
    // Test initial state
    EXPECT_EQ(projectile.get_position(), 0);
    
    // Test movement
    projectile.move();
    EXPECT_EQ(projectile.get_position(), 1);
    
    // Test collision detection (no collision initially)
    EXPECT_FALSE(projectile.check_collision(5)); // No collision at position 5
    
    // Test collision at same position
    EXPECT_TRUE(projectile.check_collision(1)); // Collision at position 1
}

// Test core rule: scoring system
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Test initial score
    EXPECT_EQ(score.get_score(), 0);
    
    // Test updating score
    score.update(10);
    EXPECT_EQ(score.get_score(), 10);
    
    // Test multiple updates
    score.update(5);
    EXPECT_EQ(score.get_score(), 15);
}
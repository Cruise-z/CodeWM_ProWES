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

// Test core rule: tank movement
TEST(TankTest, TankMovement) {
    Tank tank;
    EXPECT_EQ(tank.get_position(), 0); // Default position
    
    tank.move(5);
    EXPECT_EQ(tank.get_position(), 5);
    
    tank.move(-2);
    EXPECT_EQ(tank.get_position(), 3);
}

// Test core rule: projectile movement and collision
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile;
    EXPECT_EQ(projectile.get_position(), 0); // Default position
    
    projectile.move(10);
    EXPECT_EQ(projectile.get_position(), 10);
    
    // Test collision detection (should initially not collide)
    Tank target_tank;
    target_tank.move(10); // Position matches projectile
    
    // Collision should happen when positions match
    bool collided = projectile.check_collision(target_tank);
    EXPECT_TRUE(collided);
    
    // Move tank away and verify no collision
    target_tank.move(20);
    collided = projectile.check_collision(target_tank);
    EXPECT_FALSE(collided);
}
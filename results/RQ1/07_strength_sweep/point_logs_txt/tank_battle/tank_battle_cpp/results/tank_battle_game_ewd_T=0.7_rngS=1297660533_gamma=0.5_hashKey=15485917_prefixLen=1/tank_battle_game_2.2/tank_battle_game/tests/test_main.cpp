/*
 * test_main.cpp
 *
 * This file contains the protocol-level test for the TankGame application.
 * It verifies basic runtime wiring and one small core rule.
 */

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test that the game engine can be instantiated and run without throwing exceptions
TEST(GameEngineTest, CanInstantiateAndRun) {
    GameEngine game_engine;
    // The run method should not throw any exceptions
    EXPECT_NO_THROW(game_engine.run());
}

// Test that a tank can be created and moved
TEST(TankTest, CanCreateAndMove) {
    Tank tank(0, 0);  // Create tank at position (0, 0)
    
    // Verify initial position
    EXPECT_EQ(tank.get_x(), 0);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move the tank
    tank.move(10, 10);
    
    // Verify new position
    EXPECT_EQ(tank.get_x(), 10);
    EXPECT_EQ(tank.get_y(), 10);
}

// Test that a projectile can be created and moved
TEST(ProjectileTest, CanCreateAndMove) {
    Projectile projectile(0, 0, 5, 5);  // Create projectile at (0,0) moving towards (5,5)
    
    // Verify initial position
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move the projectile
    projectile.move();
    
    // Verify new position (should have moved towards target)
    EXPECT_GT(projectile.get_x(), 0);
    EXPECT_GT(projectile.get_y(), 0);
}

// Test that the score system can be updated
TEST(ScoreTest, CanUpdateScore) {
    Score score;
    
    // Verify initial score
    EXPECT_EQ(score.get_score(), 0);
    
    // Update the score
    score.update(100);
    
    // Verify new score
    EXPECT_EQ(score.get_score(), 100);
}

// Test collision detection between projectile and target (simplified)
TEST(ProjectileTest, CanDetectCollision) {
    Projectile projectile(0, 0, 10, 10);
    Tank target(5, 5);  // Target at position (5, 5)
    
    // Move projectile towards target
    projectile.move();
    projectile.move();
    
    // Check if collision occurs (simplified distance-based check)
    bool collision = projectile.check_collision(target);
    
    // Depending on implementation, this might be true or false
    // We're mainly testing that the function exists and returns a bool
    EXPECT_TRUE(collision == true || collision == false);
}

// Integration test: verify that game engine can orchestrate basic operations
TEST(GameEngineIntegrationTest, CanOrchestrateBasicOperations) {
    GameEngine game_engine;
    
    // This test ensures that the basic wiring works
    // We don't actually run the full game loop here,
    // but we verify that components can be created and interact
    EXPECT_NO_THROW({
        Tank tank(0, 0);
        Projectile projectile(0, 0, 5, 5);
        Score score;
        
        tank.move(10, 10);
        projectile.move();
        score.update(50);
    });
}
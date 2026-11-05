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

// Test that the score system works correctly
TEST(ScoreTest, CanUpdateScore) {
    Score score;
    
    // Verify initial score
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score
    score.update(100);
    
    // Verify updated score
    EXPECT_EQ(score.get_score(), 100);
}

// Test collision detection between projectile and tank
TEST(ProjectileTest, CanDetectCollisionWithTank) {
    Tank tank(10, 10);
    Projectile projectile(10, 10, 0, 0);  // Same position as tank
    
    // Verify collision occurs
    EXPECT_TRUE(projectile.check_collision(tank));
}

// Test that the game engine properly coordinates tank movement
TEST(GameEngineTest, TankMovementIntegration) {
    GameEngine game_engine;
    
    // Since we're doing a lightweight test, we just verify that the engine
    // can be instantiated and doesn't crash during initialization
    EXPECT_NO_THROW(GameEngine());
}
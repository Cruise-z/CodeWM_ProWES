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

// Test that a projectile can detect collision with a target (simplified test)
TEST(ProjectileTest, CanDetectCollision) {
    Projectile projectile(0, 0, 10, 10);  // Projectile moving towards (10,10)
    Tank target(10, 10);  // Target tank at (10,10)
    
    // Move projectile to the target location
    projectile.move();
    projectile.move();
    projectile.move();
    projectile.move();
    projectile.move();
    
    // Check if collision occurs (simplified check)
    bool collision = projectile.check_collision(target);
    EXPECT_TRUE(collision);
}
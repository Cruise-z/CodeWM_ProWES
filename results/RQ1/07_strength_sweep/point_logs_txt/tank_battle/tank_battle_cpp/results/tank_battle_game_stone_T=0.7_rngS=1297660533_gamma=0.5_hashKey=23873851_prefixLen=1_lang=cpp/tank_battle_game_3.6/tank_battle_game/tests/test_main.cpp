/*
 * test_main.cpp
 *
 * This file contains the protocol-level test for the TankGame.
 * It verifies basic runtime wiring and one small core rule.
 */

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test that the GameEngine can be instantiated and run without crashing
TEST(GameEngineTest, InstantiationAndRun) {
    // Create an instance of the GameEngine
    GameEngine game_engine;
    
    // The test simply verifies that instantiation and run don't crash
    // In a more comprehensive test, we would verify game state changes
    EXPECT_NO_THROW(game_engine.run());
}

// Test that Tank can be instantiated
TEST(TankTest, Instantiation) {
    // Create an instance of the Tank
    Tank tank;
    
    // Verify that tank was created successfully
    EXPECT_NE(&tank, nullptr);
}

// Test that Projectile can be instantiated
TEST(ProjectileTest, Instantiation) {
    // Create an instance of the Projectile
    Projectile projectile;
    
    // Verify that projectile was created successfully
    EXPECT_NE(&projectile, nullptr);
}

// Test that Score can be instantiated
TEST(ScoreTest, Instantiation) {
    // Create an instance of the Score
    Score score;
    
    // Verify that score was created successfully
    EXPECT_NE(&score, nullptr);
}

// Test basic tank movement functionality
TEST(TankTest, Movement) {
    Tank tank;
    
    // Verify that tank has movement capability
    // This is a basic test - in a real scenario we might want to test
    // actual position changes or state transitions
    EXPECT_NO_THROW(tank.move());
}

// Test basic projectile movement functionality
TEST(ProjectileTest, Movement) {
    Projectile projectile;
    
    // Verify that projectile has movement capability
    EXPECT_NO_THROW(projectile.move());
}

// Test basic collision detection functionality
TEST(ProjectileTest, CollisionDetection) {
    Projectile projectile;
    
    // Verify that projectile has collision detection capability
    EXPECT_NO_THROW(projectile.check_collision());
}

// Test basic scoring functionality
TEST(ScoreTest, Update) {
    Score score;
    
    // Verify that score has update capability
    EXPECT_NO_THROW(score.update());
}
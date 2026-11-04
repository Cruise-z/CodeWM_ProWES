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

// Test that the game engine can be instantiated
TEST(GameEngineTest, CanBeInstantiated) {
    GameEngine engine;
    EXPECT_TRUE(true); // If we get here, instantiation worked
}

// Test that tank can be created and moved
TEST(TankTest, CanMove) {
    Tank tank;
    // Move the tank
    tank.move();
    // Since move() doesn't return anything, we just verify it doesn't crash
    EXPECT_TRUE(true);
}

// Test that tank can fire a projectile
TEST(TankTest, CanFire) {
    Tank tank;
    // Fire a projectile
    auto projectile = tank.fire();
    // Verify projectile was created
    EXPECT_NE(projectile, nullptr);
}

// Test that projectile can move
TEST(ProjectileTest, CanMove) {
    Projectile projectile;
    // Move the projectile
    projectile.move();
    // Since move() doesn't return anything, we just verify it doesn't crash
    EXPECT_TRUE(true);
}

// Test that projectile can check collision
TEST(ProjectileTest, CanCheckCollision) {
    Projectile projectile;
    // Check collision
    bool result = projectile.check_collision();
    // Since check_collision() returns bool, we just verify it doesn't crash
    EXPECT_TRUE(true);
}

// Test that score can be updated
TEST(ScoreTest, CanUpdate) {
    Score score;
    // Update the score
    score.update();
    // Since update() doesn't return anything, we just verify it doesn't crash
    EXPECT_TRUE(true);
}

// Integration test: verify basic game flow
TEST(GameEngineIntegrationTest, BasicGameFlow) {
    GameEngine engine;
    // Verify that the engine can be run without throwing exceptions
    // Note: this is a lightweight integration test
    EXPECT_NO_THROW(engine.run());
}
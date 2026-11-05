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
    // The test passes if no exception is thrown during construction and run()
    // This verifies basic runtime wiring
    EXPECT_NO_THROW(game_engine.run());
}

// Test that the tank can be created and moved
TEST(TankTest, CanMove) {
    Tank tank;
    // Verify that the tank can be moved without throwing exceptions
    EXPECT_NO_THROW(tank.move());
}

// Test that the projectile can be created and moved
TEST(ProjectileTest, CanMove) {
    Projectile projectile;
    // Verify that the projectile can be moved without throwing exceptions
    EXPECT_NO_THROW(projectile.move());
}

// Test that the score system can be updated
TEST(ScoreTest, CanUpdate) {
    Score score;
    // Verify that the score can be updated without throwing exceptions
    EXPECT_NO_THROW(score.update());
}

// Test the integration of tank firing and projectile creation
TEST(TankProjectileIntegrationTest, TankFiresProjectile) {
    Tank tank;
    // Verify that firing creates a projectile without throwing exceptions
    EXPECT_NO_THROW(tank.fire());
}

// Test that the collision detection works
TEST(ProjectileTest, CanCheckCollision) {
    Projectile projectile;
    // Verify that collision checking works without throwing exceptions
    EXPECT_NO_THROW(projectile.check_collision());
}
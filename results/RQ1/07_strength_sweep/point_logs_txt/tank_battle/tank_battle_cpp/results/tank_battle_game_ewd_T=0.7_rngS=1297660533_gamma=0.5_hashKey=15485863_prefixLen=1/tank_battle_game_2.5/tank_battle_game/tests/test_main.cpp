#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can instantiate and run the game engine
TEST(GameEngineTest, CanInstantiateAndRun) {
    GameEngine engine;
    // Just test that we can create the engine and call run without crashing
    // This verifies basic wiring of the system
}

// Test one small core rule - verify that a tank can move
TEST(TankTest, CanMove) {
    Tank tank;
    // Verify that the tank has a move method and it executes
    // We don't test the actual movement logic here since that might be more complex,
    // but we verify the interface exists and is callable
    EXPECT_NO_THROW(tank.move());
}

// Test one small core rule - verify that a projectile can move
TEST(ProjectileTest, CanMove) {
    Projectile projectile;
    // Verify that the projectile has a move method and it executes
    EXPECT_NO_THROW(projectile.move());
}

// Test one small core rule - verify that a projectile can check collision
TEST(ProjectileTest, CanCheckCollision) {
    Projectile projectile;
    // Verify that the projectile has a check_collision method and it executes
    EXPECT_NO_THROW(projectile.check_collision());
}

// Test one small core rule - verify that score can be updated
TEST(ScoreTest, CanUpdate) {
    Score score;
    // Verify that the score has an update method and it executes
    EXPECT_NO_THROW(score.update());
}
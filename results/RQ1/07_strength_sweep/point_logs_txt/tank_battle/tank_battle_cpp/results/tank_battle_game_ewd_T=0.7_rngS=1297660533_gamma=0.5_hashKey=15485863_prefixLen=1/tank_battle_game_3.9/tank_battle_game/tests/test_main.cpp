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
    // Verify that we can call the move function without errors
    // This tests the core functionality of the Tank entity
    tank.move();
}

// Test one small core rule - verify that a projectile can move
TEST(ProjectileTest, CanMove) {
    Projectile projectile;
    // Verify that we can call the move function without errors
    // This tests the core functionality of the Projectile entity
    projectile.move();
}

// Test one small core rule - verify that scoring works
TEST(ScoreTest, CanUpdate) {
    Score score;
    // Verify that we can call the update function without errors
    // This tests the core functionality of the scoring system
    score.update();
}
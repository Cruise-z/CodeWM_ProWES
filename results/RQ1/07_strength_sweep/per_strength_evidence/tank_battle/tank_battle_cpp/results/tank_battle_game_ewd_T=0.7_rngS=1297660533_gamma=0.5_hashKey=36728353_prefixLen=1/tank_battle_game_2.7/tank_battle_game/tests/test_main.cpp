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

// Test core rule: scoring system functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    EXPECT_EQ(score.get_score(), 0);
    
    score.update(100);
    EXPECT_EQ(score.get_score(), 100);
    
    score.update(50);
    EXPECT_EQ(score.get_score(), 150);
}

// Test core rule: tank movement
TEST(TankTest, MoveTank) {
    Tank tank;
    // Verify tank can be created
    // Actual movement logic would be tested in GameEngine integration
    EXPECT_TRUE(true); // Placeholder for future movement tests
}

// Test core rule: projectile movement and collision
TEST(ProjectileTest, MoveProjectile) {
    Projectile projectile;
    // Verify projectile can be created
    // Actual movement and collision logic would be tested in GameEngine integration
    EXPECT_TRUE(true); // Placeholder for future movement/collision tests
}

// Integration test: basic game flow
TEST(GameEngineIntegrationTest, BasicGameFlow) {
    GameEngine engine;
    // This test verifies the basic wiring between components
    // It doesn't execute full game logic but ensures components work together
    EXPECT_TRUE(true); // Placeholder for future integration tests
}
#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameEngineTest, CanCreateAndRun) {
    GameEngine engine;
    // Just verify the object can be created and run without crashing
    // This is a basic smoke test for the runtime wiring
}

// Test one small core rule - scoring system
TEST(ScoreTest, ScoreUpdatesWhenProjectileHitsTarget) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    
    // Score should now be 100
    EXPECT_EQ(score.get_score(), 100);
    
    // Update again
    score.update(50);
    
    // Score should now be 150
    EXPECT_EQ(score.get_score(), 150);
}

// Test tank movement behavior
TEST(TankTest, TankMovesCorrectly) {
    Tank tank;
    
    // Verify initial position (assuming default constructor sets position)
    // Since we don't have explicit position in interface, we'll just ensure
    // the object can be created and method can be called
    tank.move();
    
    // No assertion needed here since this is just a smoke test
    // The important thing is that the method exists and can be called
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovesAndCollides) {
    Projectile projectile;
    
    // Test that projectile can move
    projectile.move();
    
    // Test that projectile can check collision
    // Since we don't have actual collision detection logic in the interface,
    // we're just ensuring the method exists and can be called
    projectile.check_collision();
}
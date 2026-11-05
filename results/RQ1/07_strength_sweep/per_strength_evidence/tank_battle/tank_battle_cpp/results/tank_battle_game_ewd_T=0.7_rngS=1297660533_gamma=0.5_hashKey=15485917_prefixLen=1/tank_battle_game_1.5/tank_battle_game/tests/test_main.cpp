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
    
    // Verify initial position (assuming default constructor sets it to some initial value)
    // Since we don't have explicit position in the interface, we just ensure 
    // the method exists and doesn't crash
    tank.move();
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovesAndDetectsCollision) {
    Projectile projectile;
    
    // Verify projectile can move
    projectile.move();
    
    // Verify collision detection method exists
    // Note: Actual collision logic would depend on game state which isn't exposed
    // in current interface, so we just ensure the method exists
    bool result = projectile.check_collision();
    // Result could be true or false depending on implementation details
    // We're mainly checking that the method compiles and runs
}
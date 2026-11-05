#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can instantiate the core classes
TEST(RuntimeWiringTest, CanInstantiateGameEngine) {
    GameEngine engine;
    EXPECT_TRUE(true); // If we get here, instantiation worked
}

TEST(RuntimeWiringTest, CanInstantiateTank) {
    Tank tank;
    EXPECT_TRUE(true); // If we get here, instantiation worked
}

TEST(RuntimeWiringTest, CanInstantiateProjectile) {
    Projectile projectile;
    EXPECT_TRUE(true); // If we get here, instantiation worked
}

TEST(RuntimeWiringTest, CanInstantiateScore) {
    Score score;
    EXPECT_TRUE(true); // If we get here, instantiation worked
}

// Test one small core rule: projectile movement and collision detection
TEST(ProjectileMovementTest, ProjectileMovesAndDetectsCollision) {
    // Create a projectile at position (0, 0) moving right
    Projectile projectile(0, 0, 1, 0);
    
    // Move the projectile
    projectile.move();
    
    // Check that it moved correctly
    EXPECT_FLOAT_EQ(projectile.get_x(), 1.0f);
    EXPECT_FLOAT_EQ(projectile.get_y(), 0.0f);
    
    // Create a tank at position (2, 0) that should be hit
    Tank target_tank(2, 0);
    
    // Check collision - should detect collision since projectile is at (1,0) and tank at (2,0)
    // Assuming collision radius of 1.0f for both
    bool hit = projectile.check_collision(target_tank);
    EXPECT_TRUE(hit);
}

// Test scoring system
TEST(ScoreTest, ScoreUpdatesCorrectly) {
    Score score;
    
    // Initially score should be 0
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score by destroying one tank
    score.update(1);
    
    // Score should now be 100 (assuming 100 points per tank)
    EXPECT_EQ(score.get_score(), 100);
    
    // Update score again
    score.update(1);
    
    // Score should now be 200
    EXPECT_EQ(score.get_score(), 200);
}

// Test tank firing behavior
TEST(TankTest, TankFiresProjectile) {
    Tank tank(0, 0);
    
    // Fire projectile
    auto projectile = tank.fire();
    
    // Check that a projectile was created
    ASSERT_NE(projectile, nullptr);
    
    // Check initial position matches tank position
    EXPECT_FLOAT_EQ(projectile->get_x(), 0.0f);
    EXPECT_FLOAT_EQ(projectile->get_y(), 0.0f);
    
    // Check initial direction is forward (assumed to be positive x)
    EXPECT_FLOAT_EQ(projectile->get_dx(), 1.0f);
    EXPECT_FLOAT_EQ(projectile->get_dy(), 0.0f);
}
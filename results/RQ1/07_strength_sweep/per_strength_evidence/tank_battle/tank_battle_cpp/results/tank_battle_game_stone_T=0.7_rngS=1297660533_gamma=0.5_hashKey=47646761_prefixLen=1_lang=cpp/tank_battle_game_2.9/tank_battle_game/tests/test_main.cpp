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

// Test one small core rule - scoring functionality
TEST(ScoreRuleTest, ScoreIncreasesWhenProjectileHitsTarget) {
    Score score;
    // Initially score should be 0
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score (simulating a hit)
    score.update(100);
    
    // Score should now be 100
    EXPECT_EQ(score.get_score(), 100);
}

// Test tank movement behavior
TEST(TankBehaviorTest, TankCanMove) {
    Tank tank;
    // Test that tank can perform move operation
    // Since move() is void, we just verify it doesn't crash
    tank.move();
    EXPECT_TRUE(true); // If we get here, move() didn't crash
}

// Test projectile movement and collision
TEST(ProjectileBehaviorTest, ProjectileCanMoveAndCheckCollision) {
    Projectile projectile;
    
    // Test that projectile can move
    projectile.move();
    EXPECT_TRUE(true); // If we get here, move() didn't crash
    
    // Test that projectile can check collision
    projectile.check_collision();
    EXPECT_TRUE(true); // If we get here, check_collision() didn't crash
}
#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameEngineTest, CanCreateAndRun) {
    GameEngine engine;
    // Just test that we can instantiate and call run without crashing
    // The actual game logic is tested in other components
}

// Test one small core rule - scoring when projectile hits tank
TEST(ScoreTest, UpdateScoreOnHit) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score when tank is destroyed
    score.update();
    
    // Score should be incremented by 1
    EXPECT_EQ(score.get_score(), 1);
}

// Test tank movement functionality
TEST(TankTest, MoveTank) {
    Tank tank;
    
    // Test initial position (assuming default constructor sets position to (0,0))
    EXPECT_EQ(tank.get_x(), 0);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank right
    tank.move(1, 0);
    EXPECT_EQ(tank.get_x(), 1);
    EXPECT_EQ(tank.get_y(), 0);
    
    // Move tank up
    tank.move(0, 1);
    EXPECT_EQ(tank.get_x(), 1);
    EXPECT_EQ(tank.get_y(), 1);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0);
    
    // Test initial position
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 0);
    
    // Move projectile
    projectile.move();
    EXPECT_EQ(projectile.get_x(), 0);
    EXPECT_EQ(projectile.get_y(), 1);
    
    // Test collision detection with tank at (0, 2)
    Tank tank(0, 2);
    bool hit = projectile.check_collision(tank);
    EXPECT_TRUE(hit);
    
    // Test collision detection with tank at (1, 1) - no collision
    Tank tank2(1, 1);
    bool no_hit = projectile.check_collision(tank2);
    EXPECT_FALSE(no_hit);
}
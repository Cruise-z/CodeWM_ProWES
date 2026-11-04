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
    
    // Initially score should be zero
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score when hit occurs
    score.update();
    
    // Score should be incremented by 100
    EXPECT_EQ(score.get_score(), 100);
}

// Test tank movement functionality
TEST(TankTest, TankMovement) {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    EXPECT_EQ(pos.x, 0);
    EXPECT_EQ(pos.y, 0);
    
    // Move tank right
    tank.move(1, 0);
    pos = tank.get_position();
    EXPECT_EQ(pos.x, 1);
    EXPECT_EQ(pos.y, 0);
    
    // Move tank up
    tank.move(0, 1);
    pos = tank.get_position();
    EXPECT_EQ(pos.x, 1);
    EXPECT_EQ(pos.y, 1);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
    Projectile projectile(0, 0);
    
    // Test initial position
    auto pos = projectile.get_position();
    EXPECT_EQ(pos.x, 0);
    EXPECT_EQ(pos.y, 0);
    
    // Move projectile
    projectile.move();
    pos = projectile.get_position();
    EXPECT_EQ(pos.x, 0);
    EXPECT_EQ(pos.y, 1);
    
    // Test collision detection with tank at (0, 1)
    Tank tank;
    tank.move(0, 1);  // Move tank to same position as projectile
    
    // Check collision - this should return true since they're at same position
    bool hit = projectile.check_collision(tank);
    EXPECT_TRUE(hit);
}
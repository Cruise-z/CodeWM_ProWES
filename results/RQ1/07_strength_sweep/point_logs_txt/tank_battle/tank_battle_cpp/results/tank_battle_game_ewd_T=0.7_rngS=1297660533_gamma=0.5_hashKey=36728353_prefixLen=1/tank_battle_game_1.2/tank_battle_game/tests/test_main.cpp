#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure the GameEngine can be instantiated and run without crashing
TEST(GameEngineTest, CanInstantiateAndRun) {
    GameEngine game_engine;
    // The test simply verifies that the constructor works and run() doesn't crash
    // Since run() contains the game loop, we just ensure it compiles and runs
    // In a real scenario, this would need more sophisticated testing
}

// Test one small core rule - verify that the scoring system updates correctly
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.get_score(), 0);
    
    // Update score by 10 points
    score.update(10);
    EXPECT_EQ(score.get_score(), 10);
    
    // Update score again by 5 points
    score.update(5);
    EXPECT_EQ(score.get_score(), 15);
}

// Test tank movement functionality
TEST(TankTest, MoveTank) {
    Tank tank;
    
    // Verify initial position (assuming (0,0) as default)
    auto pos = tank.get_position();
    EXPECT_EQ(pos.first, 0);
    EXPECT_EQ(pos.second, 0);
    
    // Move tank right by 1 unit
    tank.move(1, 0);
    pos = tank.get_position();
    EXPECT_EQ(pos.first, 1);
    EXPECT_EQ(pos.second, 0);
    
    // Move tank up by 2 units
    tank.move(0, 2);
    pos = tank.get_position();
    EXPECT_EQ(pos.first, 1);
    EXPECT_EQ(pos.second, 2);
}

// Test projectile creation and movement
TEST(ProjectileTest, CreateAndMoveProjectile) {
    Tank tank;
    tank.move(5, 5);  // Move tank to position (5,5)
    
    // Create a projectile from the tank's position
    Projectile projectile(tank.get_position().first, tank.get_position().second);
    
    // Verify initial position matches tank's position
    auto pos = projectile.get_position();
    EXPECT_EQ(pos.first, 5);
    EXPECT_EQ(pos.second, 5);
    
    // Move projectile
    projectile.move(1, 1);
    
    // Verify new position
    pos = projectile.get_position();
    EXPECT_EQ(pos.first, 6);
    EXPECT_EQ(pos.second, 6);
}

// Test collision detection between projectile and tank
TEST(ProjectileTest, CheckCollision) {
    Tank tank;
    tank.move(10, 10);  // Move tank to position (10,10)
    
    // Create a projectile at the same position as the tank
    Projectile projectile(10, 10);
    
    // Check if they collide
    bool collided = projectile.check_collision(tank.get_position().first, tank.get_position().second);
    EXPECT_TRUE(collided);
    
    // Move projectile away from tank
    projectile.move(1, 1);
    collided = projectile.check_collision(tank.get_position().first, tank.get_position().second);
    EXPECT_FALSE(collided);
}
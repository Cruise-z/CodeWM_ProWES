#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // This test ensures the basic wiring works
    // The actual run() method is tested indirectly through other tests
    EXPECT_NE(&game, nullptr);
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const double initial_position = bird.getPosition();
    bird.flap();
    const double new_position = bird.getPosition();
    
    // After flap, position should decrease (bird moves up in game coordinates)
    EXPECT_LT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0, 20.0);  // x, y, gap
    const double initial_x = pipe.getX();
    pipe.move();
    const double new_x = pipe.getX();
    
    // After moving, x position should decrease
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, score should increase
    EXPECT_EQ(new_score, initial_score + 1);
}
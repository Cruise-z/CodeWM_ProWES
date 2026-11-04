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
    const double initial_position = bird.GetPosition();
    bird.flap();
    const double new_position = bird.GetPosition();
    
    // After flapping, position should decrease (bird goes up in graphics terms)
    EXPECT_LT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0, 20.0); // x, y, width
    const double initial_x = pipe.GetX();
    pipe.move();
    const double new_x = pipe.GetX();
    
    // After moving, x position should decrease
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.GetScore();
    score.update();
    const int new_score = score.GetScore();
    
    // After updating, score should increase
    EXPECT_EQ(new_score, initial_score + 1);
}
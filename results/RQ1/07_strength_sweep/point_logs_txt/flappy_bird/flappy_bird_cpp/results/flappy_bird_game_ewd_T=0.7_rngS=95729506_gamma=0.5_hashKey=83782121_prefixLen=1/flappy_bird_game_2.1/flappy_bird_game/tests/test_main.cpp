#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just ensure it doesn't crash on construction and run
    // The actual game loop logic is tested in other modules
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const double initial_position = bird.getPosition();
    bird.flap();
    const double new_position = bird.getPosition();
    
    // After flap, position should increase (assuming gravity pulls down)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0); // Initial x position 100, y position 50
    const double initial_x = pipe.getX();
    pipe.move();
    const double new_x = pipe.getX();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}
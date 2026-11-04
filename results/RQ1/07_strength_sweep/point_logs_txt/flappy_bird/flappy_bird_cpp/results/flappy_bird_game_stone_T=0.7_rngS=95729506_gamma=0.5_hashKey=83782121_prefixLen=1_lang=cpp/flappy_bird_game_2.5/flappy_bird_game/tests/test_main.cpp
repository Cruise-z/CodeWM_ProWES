#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // Just checking that we can create the object and call run without exceptions
    // Since run() is a void function, we can't easily test its behavior without
    // more complex mocking or integration testing
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const float initial_position = bird.getPosition();
    bird.flap();
    const float new_position = bird.getPosition();
    
    // After flapping, position should increase (assuming positive y is up)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 0.0f, 0.0f); // x=100, y=0, gap=0
    const float initial_x = pipe.getX();
    pipe.move();
    const float new_x = pipe.getX();
    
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
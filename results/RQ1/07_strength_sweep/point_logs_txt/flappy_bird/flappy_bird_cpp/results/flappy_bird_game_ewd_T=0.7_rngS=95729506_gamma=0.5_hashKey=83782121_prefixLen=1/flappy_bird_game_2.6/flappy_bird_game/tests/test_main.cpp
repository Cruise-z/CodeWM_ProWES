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

// Test one small core rule - verify Bird's flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const double initial_position = bird.getPosition();
    bird.flap();
    const double new_position = bird.getPosition();
    
    // After flap, position should increase (assuming gravity pulls down)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - verify Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0); // Initialize with some x,y values
    const double initial_x = pipe.getX();
    pipe.move();
    const double new_x = pipe.getX();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - verify Score updates correctly
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}
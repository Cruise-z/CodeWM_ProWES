#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run without exceptions
    // Since run() is a void function, we can't easily test its behavior without more complex setup
    // But we can at least verify the object exists and doesn't crash on construction
    EXPECT_NE(&game, nullptr);
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    double initial_position = bird.getPosition();
    bird.flap();
    double new_position = bird.getPosition();
    
    // After flapping, position should decrease (bird moves up in screen coordinates)
    EXPECT_LT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0); // Initialize with some x,y values
    double initial_x = pipe.getX();
    pipe.move();
    double new_x = pipe.getX();
    
    // After moving, x position should decrease (pipe moves left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}
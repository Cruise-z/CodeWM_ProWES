#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just verify that the object can be created and run without throwing exceptions
    // The actual game loop logic is tested in other modules
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flapping, position should increase (assuming upward movement)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 50.0f);  // Initial x position = 100, y = 50
    float initial_x = pipe.getX();
    
    pipe.move();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(pipe.getX(), initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    
    score.update();
    
    // After updating, score should increase by 1
    EXPECT_EQ(score.getScore(), initial_score + 1);
}
#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run()
    // The actual game logic is tested in other modules
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesHeight) {
    Bird bird;
    double initial_height = bird.getHeight();
    bird.flap();
    double new_height = bird.getHeight();
    
    // After flap, height should increase (assuming gravity pulls down)
    EXPECT_GT(new_height, initial_height);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100, 200);  // x position, y position
    double initial_x = pipe.getX();
    pipe.move();
    double new_x = pipe.getX();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreIncreases) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    
    // After updating, score should increase
    EXPECT_GT(new_score, initial_score);
}
#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that the object can be created and run without throwing exceptions
    // The actual game logic is tested in other components
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flapping, position should decrease (bird goes up in graphics coordinates)
    EXPECT_LT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 200.0f);  // Initialize with some x,y values
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    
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
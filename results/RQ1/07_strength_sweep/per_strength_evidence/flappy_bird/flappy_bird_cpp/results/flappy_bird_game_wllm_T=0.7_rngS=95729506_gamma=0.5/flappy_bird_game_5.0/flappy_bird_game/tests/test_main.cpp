#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Just verify the object can be constructed
        assert(true);
    }

    // Test one small core rule: Bird flap functionality
    {
        Bird bird;
        // Verify initial position
        assert(bird.GetPosition() == 0);
        
        // Test flap action
        bird.flap();
        // After flap, bird should move up (position increases)
        assert(bird.GetPosition() > 0);
        
        // Test fall action
        bird.fall();
        // After fall, bird should move down (position decreases or stays)
        assert(bird.GetPosition() >= 0);
    }

    // Test Pipe generation and movement
    {
        Pipe pipe;
        // Verify initial state
        assert(pipe.GetX() >= 0);
        
        // Move pipe
        pipe.move();
        // After moving, x should decrease (assuming left-to-right movement)
        int old_x = pipe.GetX();
        pipe.move();
        assert(pipe.GetX() < old_x);
    }

    // Test Score update
    {
        Score score;
        // Verify initial score
        assert(score.GetScore() == 0);
        
        // Update score
        score.update();
        // After update, score should increase
        assert(score.GetScore() == 1);
    }

    return 0;
}
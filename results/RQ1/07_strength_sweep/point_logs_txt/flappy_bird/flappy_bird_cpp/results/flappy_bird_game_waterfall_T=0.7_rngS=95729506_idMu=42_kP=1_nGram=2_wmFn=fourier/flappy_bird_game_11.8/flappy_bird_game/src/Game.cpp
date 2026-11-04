#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Run the main game loop.
 * 
 * This method initializes the game state and executes the main game loop
 * until the game ends. It coordinates updates to the bird, pipes, and score.
 */
void Game::run() {
    // Initialize game components
    Bird bird;
    Pipe pipe;
    Score score;
    
    // Generate initial pipe
    pipe.generate(800.0f);  // Start pipe off-screen to the right
    
    // Main game loop
    while (true) {
        // Update bird position
        bird.fall();
        
        // Move pipe
        pipe.move();
        
        // Update score (simple scoring when pipe passes)
        if (pipe.hasBirdPassed(100.0f)) {  // Bird is at x=100
            score.update();
        }
        
        // Check if pipe is off-screen and generate new one
        if (pipe.isOffScreen()) {
            pipe.generate(800.0f);
            score.reset();  // Reset score when new pipe appears?
        }
        
        // Break condition for demonstration (in a real game, this would be more complex)
        // For now, break after some iterations for testing purposes
        break;
    }
}
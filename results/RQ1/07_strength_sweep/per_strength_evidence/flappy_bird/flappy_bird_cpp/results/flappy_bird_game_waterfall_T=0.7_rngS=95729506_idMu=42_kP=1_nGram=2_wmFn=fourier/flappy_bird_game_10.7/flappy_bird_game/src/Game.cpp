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
    bird.flap();  // Start the bird falling
    pipe.generate();  // Generate the first pipe
    
    // Main game loop
    while (true) {
        // Update bird position
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score (this is a simplified version)
        // In a real implementation, this would check if the bird passed a pipe
        score.update();
        
        // Check for collisions or game end conditions here
        // For now, just continue the loop
        
        // Break condition could be added here for game over
        // For example: if (bird.collidesWith(pipe)) { break; }
    }
}
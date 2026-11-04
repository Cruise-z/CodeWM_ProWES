#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles updates to the bird's position,
 * pipe movement, and score calculation.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with logic to update bird position, move pipes, check collisions, etc.
    // For now, we'll just demonstrate the orchestration between components.
    
    // Example usage of the components:
    bird.flap();  // Make the bird flap
    bird.fall();  // Apply gravity
    
    pipe.move();  // Move the pipe
    pipe.generate();  // Generate a new pipe if needed
    
    score.update();  // Update score (this is a simplified version)
}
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
    // with logic to update bird, pipes, and score, handle input, etc.
    
    // For now, we'll just demonstrate the basic interaction between components
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
}
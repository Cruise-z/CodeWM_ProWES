#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game execution by managing
 * the bird's movement, pipe generation/movement, and score updates.
 */
void Game::run() {
    // Initialize game components
    Bird bird;
    Pipe pipe;
    Score score;
    
    // Game loop simulation
    // In a real implementation, this would contain the actual game loop
    // with timing, input handling, collision detection, etc.
    
    // For now, we just demonstrate the coordination of components
    bird.flap();
    bird.fall();
    
    pipe.generate();
    pipe.move();
    
    score.update();
}
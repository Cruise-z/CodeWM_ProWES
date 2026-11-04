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
    
    // Example of how the components would interact in a real game loop:
    // while (!gameOver()) {
    //     bird.fall();
    //     pipe.move();
    //     if (pipe.isOffScreen()) {
    //         pipe.generate();
    //     }
    //     if (bird.collidesWith(pipe)) {
    //         // Handle collision
    //     }
    //     if (bird.passesPipe(pipe)) {
    //         score.update();
    //         pipe.setPassed();
    //     }
    // }
}
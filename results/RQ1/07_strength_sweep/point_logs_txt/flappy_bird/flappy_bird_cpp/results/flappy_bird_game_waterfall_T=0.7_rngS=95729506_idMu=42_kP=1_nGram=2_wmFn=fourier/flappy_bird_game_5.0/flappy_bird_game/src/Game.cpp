#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game() : bird(Bird()), pipe(Pipe()), score(Score()) {}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles bird movement, pipe generation/movement,
 * collision detection, and score updates.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with logic for handling input, updating game state, and rendering
    // For this protocol test, we'll just demonstrate basic instantiation
    // and that the components can be accessed
    
    // Example usage of the components (this would be more complex in a real game):
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
}
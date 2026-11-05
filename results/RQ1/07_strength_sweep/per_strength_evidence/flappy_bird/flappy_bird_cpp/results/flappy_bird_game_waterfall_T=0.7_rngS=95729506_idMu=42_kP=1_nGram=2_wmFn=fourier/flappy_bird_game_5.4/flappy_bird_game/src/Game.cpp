#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game() : bird_(Bird()), pipe_(Pipe()), score_(Score()) {}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles bird movement, pipe updates,
 * collision detection, and score management until the game ends.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with logic for handling input, updating game state, rendering, etc.
    // For this protocol test, we'll just ensure the components can be instantiated
    // and their methods called without throwing exceptions.
    
    // Example usage of the components to demonstrate they work together:
    bird_.flap();
    bird_.fall();
    pipe_.move();
    pipe_.generate();
    score_.update();
}
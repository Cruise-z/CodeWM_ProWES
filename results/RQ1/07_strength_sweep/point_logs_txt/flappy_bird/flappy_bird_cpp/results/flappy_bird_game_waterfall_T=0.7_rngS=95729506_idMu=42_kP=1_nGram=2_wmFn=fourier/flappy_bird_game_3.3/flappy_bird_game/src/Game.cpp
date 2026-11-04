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
 * Executes the game loop which handles bird movement, pipe generation/movement,
 * collision detection, and score updates.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with logic for handling input, updating game state, rendering, etc.
    // For this protocol test, we'll keep it simple and just demonstrate
    // that the components can be orchestrated together.
    
    // Example of basic orchestration:
    bird_.flap();
    pipe_.move();
    score_.update();
}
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
    // For now, we'll just demonstrate the basic orchestration
    bird_.flap();
    pipe_.move();
    score_.update();
}
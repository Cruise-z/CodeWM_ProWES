#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game() {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop logic that orchestrates
 * the behavior of all game entities including bird movement, pipe generation,
 * and score updates.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with logic for handling input, updating game state, and rendering
    // For this minimal implementation, we'll just demonstrate the orchestration
    bird.flap();
    pipe.move();
    score.update();
}
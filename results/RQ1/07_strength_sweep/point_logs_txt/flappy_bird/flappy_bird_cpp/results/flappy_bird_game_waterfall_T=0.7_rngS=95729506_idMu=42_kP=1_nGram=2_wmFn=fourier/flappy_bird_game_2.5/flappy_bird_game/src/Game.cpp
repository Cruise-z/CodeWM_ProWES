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
    // For now, we'll just demonstrate the orchestration of components
    bird.flap();
    pipe.move();
    score.update();
}
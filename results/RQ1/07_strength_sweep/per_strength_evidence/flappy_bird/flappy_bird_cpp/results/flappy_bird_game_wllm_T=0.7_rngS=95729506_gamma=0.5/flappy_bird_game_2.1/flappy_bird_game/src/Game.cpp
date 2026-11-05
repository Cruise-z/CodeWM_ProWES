#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 * 
 * @param bird Reference to the bird entity
 * @param pipe Reference to the pipe entity
 * @param score Reference to the score system
 */
Game::Game(Bird& bird, Pipe& pipe, Score& score)
    : bird(bird), pipe(pipe), score(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling the appropriate
 * methods on the bird, pipe, and score components.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just call the methods to demonstrate the orchestration
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
}
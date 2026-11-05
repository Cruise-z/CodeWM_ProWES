#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game() : bird(Bird()), pipe(Pipe()), score(Score()) {
    // Constructor initializes the game entities
}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles updates to the bird, pipes,
 * score, and rendering until the game ends.
 */
void Game::run() {
    // Game loop - simplified for this implementation
    // In a real implementation, this would contain rendering and input handling
    bird.flap();  // Simulate bird flapping
    pipe.move();  // Move the pipe
    pipe.generate();  // Generate new pipe if needed
    score.update();  // Update score if bird passes pipe
    
    // Note: In a real implementation, there would be more complex game logic here,
    // including collision detection, game state management, etc.
}
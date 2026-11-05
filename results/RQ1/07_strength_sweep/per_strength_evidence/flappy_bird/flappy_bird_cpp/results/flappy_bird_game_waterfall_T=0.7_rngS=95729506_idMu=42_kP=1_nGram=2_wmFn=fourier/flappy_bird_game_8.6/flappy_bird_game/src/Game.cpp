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
 * Executes the game loop which handles updates to the bird, pipes,
 * score, and rendering until the game ends.
 */
void Game::run() {
    // Game loop would typically include rendering and input handling
    // For this simplified version, we'll just demonstrate the orchestration
    
    // In a real implementation, this would contain the main game loop
    // with logic to update all entities, handle collisions, etc.
    
    // Example of basic orchestration:
    bird.flap();  // Simulate bird flapping
    pipe.move();  // Move pipe towards the bird
    pipe.generate();  // Generate new pipe if needed
    score.update();  // Update score when bird passes pipe
    
    // Note: In a real implementation, proper collision detection
    // and game state management would be included here
}
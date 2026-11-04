#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game logic loop that
 * orchestrates the behavior of all game entities.
 */
void Game::run() {
    // Initialize game entities
    Bird bird;
    Pipe pipe;
    Score score;
    
    // Generate initial pipe
    pipe.generate(800.0f);
    
    // Game loop
    while (true) {
        // Handle bird flapping (this would typically be triggered by input)
        bird.flap();
        
        // Update bird position
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Break condition for demo purposes - in a real game this would be more complex
        if (pipe.isOffScreen()) {
            break;
        }
    }
}
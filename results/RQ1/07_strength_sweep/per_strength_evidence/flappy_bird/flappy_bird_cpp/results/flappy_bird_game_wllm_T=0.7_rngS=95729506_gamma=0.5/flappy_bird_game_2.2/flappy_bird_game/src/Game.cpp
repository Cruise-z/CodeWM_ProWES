#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game run implementation
void Game::run() {
    // Initialize game state
    bird.flap();  // Start the bird flying
    pipe.generate();  // Generate initial pipe
    
    // Game loop
    while (true) {
        // Update game entities
        bird.fall();
        pipe.move();
        score.update();
        
        // Check if pipe is off screen to generate new one
        if (pipe.is_off_screen()) {
            pipe.generate();
        }
        
        // Break condition for demo purposes
        // In a real implementation, this would check game over conditions
        break;
    }
}
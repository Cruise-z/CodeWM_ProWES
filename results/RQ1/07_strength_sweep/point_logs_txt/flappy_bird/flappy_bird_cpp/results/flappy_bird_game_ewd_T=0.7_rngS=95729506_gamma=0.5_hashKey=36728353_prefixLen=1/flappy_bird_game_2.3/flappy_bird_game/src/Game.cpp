#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // Initialize game state
    bird.flap(); // Start with a flap to give initial upward momentum
    pipe.generate(400.0f, 200.0f); // Generate initial pipe
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) { // Simulate 10 game steps
        bird.fall(); // Apply gravity
        pipe.move(); // Move pipe towards left
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            pipe.generate(400.0f, 200.0f); // Generate new pipe
        }
        
        // Update score when bird passes pipe
        if (pipe.getX() < 50.0f) { // Assuming bird starts at x=50
            score.update();
        }
    }
}
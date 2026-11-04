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
    bird.flap();  // Initial flap to start the game
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        bird.fall();  // Bird falls due to gravity
        pipe.move();  // Pipe moves left
        
        // Check if bird passed the pipe
        if (pipe.isOffScreen()) {
            score.update();  // Update score when pipe is passed
            pipe.generate(800.0f, 300.0f);  // Generate new pipe
        }
    }
}
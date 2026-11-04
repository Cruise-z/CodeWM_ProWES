#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game loop implementation
void Game::run() {
    // Initialize game components
    bird.flap();  // Start the bird in a flapping motion
    pipe.generate(100.0f, 50.0f, 20.0f);  // Generate initial pipe
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate 10 frames for testing
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipe towards left
        score.update();  // Update score
    }
}
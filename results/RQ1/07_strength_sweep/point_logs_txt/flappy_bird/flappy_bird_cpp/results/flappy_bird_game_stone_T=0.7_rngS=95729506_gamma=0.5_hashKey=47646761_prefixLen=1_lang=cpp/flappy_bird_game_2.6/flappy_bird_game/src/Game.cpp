#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game execution loop
void Game::run() {
    // Initialize game components
    bird.flap();  // Start with a flap
    pipe.generate();  // Generate initial pipe
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate some game ticks
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        score.update();  // Update score
    }
}
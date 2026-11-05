#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor initializes references to domain entities
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Main game loop implementation
void Game::run() {
    // Initialize game state
    bird.flap();  // Start bird with an initial flap
    
    // Game loop - in a real implementation this would run until game over
    for (int i = 0; i < 10; ++i) {  // Simulate a few iterations for testing
        // Update bird physics
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score (simplified - in real game this would happen when bird passes pipes)
        score.update();
    }
}
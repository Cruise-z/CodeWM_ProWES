#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() 
    : bird_(Bird{}), 
      pipe_(Pipe{}), 
      score_(Score{}) {
}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Initialize game state
    bird_.flap();  // Start with a flap to give initial lift
    pipe_.generate();  // Generate initial pipe
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 iterations for testing purposes
        bird_.fall();  // Apply gravity
        pipe_.move();  // Move pipes
        score_.update();  // Update score
    }
}
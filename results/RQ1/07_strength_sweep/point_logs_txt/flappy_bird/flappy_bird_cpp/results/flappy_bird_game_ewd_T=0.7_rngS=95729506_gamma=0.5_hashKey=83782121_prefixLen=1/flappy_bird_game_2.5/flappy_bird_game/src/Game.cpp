#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() 
    : bird_(new Bird()),
      pipe_(new Pipe()),
      score_(new Score()) {
}

// Destructor implementation
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Run method implementation
void Game::run() {
    // Initialize game state
    bird_.flap();  // Start with a flap to get the bird moving
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        bird_.fall();  // Apply gravity
        pipe_.move();  // Move pipes
        score_.update();  // Update score
        
        // Check if bird passed a pipe
        if (pipe_.isOffScreen()) {
            pipe_.generate();  // Generate new pipe
        }
    }
}
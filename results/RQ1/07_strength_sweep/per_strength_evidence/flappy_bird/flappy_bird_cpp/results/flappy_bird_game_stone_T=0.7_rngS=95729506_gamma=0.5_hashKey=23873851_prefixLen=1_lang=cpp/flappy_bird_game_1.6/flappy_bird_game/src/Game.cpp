#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(new Bird()), pipe_(new Pipe(400.0, 300.0, 100.0)), score_(new Score()) {}

// Destructor implementation
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop logic
    // For now, we'll just demonstrate the basic structure
    
    // Example usage of the components
    bird_.flap();  // Bird flaps
    pipe_.move();  // Pipe moves
    score_.update();  // Score updates
    
    // In a full implementation, this would contain:
    // - Game loop with timing
    // - Input handling
    // - Collision detection
    // - Rendering logic (if applicable)
}
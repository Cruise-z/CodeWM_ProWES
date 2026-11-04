#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(new Bird()), pipe_(new Pipe(300.0f, 0.0f)), score_(new Score()) {}

// Destructor implementation
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Run method implementation
void Game::run() {
    // Basic game loop - this is a simplified version
    // In a real implementation, this would contain proper game loop logic
    // with input handling, updates, rendering, etc.
    
    // For now, just demonstrate the interaction between components
    bird_.flap();  // Bird flaps
    pipe_.move();  // Pipe moves
    score_.update();  // Score updates
}
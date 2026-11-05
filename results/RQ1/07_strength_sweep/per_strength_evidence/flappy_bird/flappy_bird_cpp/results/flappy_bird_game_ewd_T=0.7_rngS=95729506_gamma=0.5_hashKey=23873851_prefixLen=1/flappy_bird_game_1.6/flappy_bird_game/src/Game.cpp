#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe(400.0f, 300.0f)), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic structure
    bird_.flap();  // Bird flaps once
    pipe_.move();  // Pipe moves once
    score_.update();  // Score updates once
}
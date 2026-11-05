#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe(400.0, 300.0)), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic structure
    bird_.flap();  // Example usage of bird functionality
    pipe_.move();  // Example usage of pipe functionality
    score_.update();  // Example usage of score functionality
}
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe()), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Game loop would typically go here
    // For now, we'll just demonstrate the components working together
    
    // Example usage of the components
    bird_.flap();
    pipe_.move();
    score_.update();
}
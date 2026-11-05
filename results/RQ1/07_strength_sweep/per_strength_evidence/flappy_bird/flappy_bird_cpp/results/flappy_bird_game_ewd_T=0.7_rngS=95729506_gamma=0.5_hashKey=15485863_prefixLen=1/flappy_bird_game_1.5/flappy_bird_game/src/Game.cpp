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
    // Main game loop would go here
    // For now, just demonstrate that we can use the components
    bird_.flap();
    pipe_.move();
    score_.update();
}
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe(100.0f, 0.0f, 0.0f)), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop logic
    // For now, we'll just demonstrate that the components can be used
    bird_.flap();
    pipe_.move();
    score_.update();
}
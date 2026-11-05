#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe(400.0f, 0.0f, 150.0f)), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop
    // For now, we'll just demonstrate the basic orchestration
    bird_.flap();
    pipe_.move();
    score_.update();
}
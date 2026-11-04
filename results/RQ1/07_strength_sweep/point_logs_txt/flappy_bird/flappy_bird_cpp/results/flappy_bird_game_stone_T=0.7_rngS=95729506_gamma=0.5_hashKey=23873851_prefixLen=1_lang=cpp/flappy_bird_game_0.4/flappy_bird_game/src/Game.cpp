#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(new Bird()), pipe_(new Pipe(400.0f, 300.0f)), score_(new Score()) {}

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
    bird_.flap();
    pipe_.move();
    score_.update();
}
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
    // In a real implementation, this would contain the main game loop
    // For now, we'll just call the methods to demonstrate the interface works
    bird_.flap();
    pipe_.move();
    score_.update();
}
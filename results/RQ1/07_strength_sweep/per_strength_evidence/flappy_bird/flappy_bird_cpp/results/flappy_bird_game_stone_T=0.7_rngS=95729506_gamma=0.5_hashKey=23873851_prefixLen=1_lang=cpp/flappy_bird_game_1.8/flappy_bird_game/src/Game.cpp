#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() : bird_(new Bird()), pipe_(new Pipe(300.0, 0.0, 100.0)), score_(new Score()) {}

// Destructor implementation
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Run method implementation
void Game::run() {
    // Game loop - simplified for this implementation
    bird_.flap();  // Bird flaps once at start
    pipe_.move();  // Pipe moves once
    score_.update();  // Score updates once
}
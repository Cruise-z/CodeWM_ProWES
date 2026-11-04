#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game()
    : bird_(new Bird())
    , pipe_(new Pipe(200.0f, 100.0f))
    , score_(new Score()) {
}

Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

void Game::run() {
    // Basic game loop simulation
    bird_.flap();
    pipe_.move();
    score_.update();
}
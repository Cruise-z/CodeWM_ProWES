#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game() : bird_(new Bird()), pipe_(new Pipe(100, 200)), score_(new Score()) {}

Game::~Game() {
    delete bird_;
    delete pipe_;
    delete score_;
}

void Game::run() {
    // Simple game loop for demonstration
    bird_->flap();
    pipe_->move();
    score_->update();
}
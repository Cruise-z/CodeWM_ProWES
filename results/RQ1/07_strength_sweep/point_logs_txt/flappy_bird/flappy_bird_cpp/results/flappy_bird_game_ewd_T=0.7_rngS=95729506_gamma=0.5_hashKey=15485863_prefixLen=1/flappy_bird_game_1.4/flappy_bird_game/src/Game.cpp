#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game() : bird_(new Bird()), pipe_(new Pipe(400.0f, 300.0f)), score_(new Score()) {}

Game::~Game() {
    delete bird_;
    delete pipe_;
    delete score_;
}

void Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        bird_->flap();
        pipe_->move();
        score_->update();
    }
}
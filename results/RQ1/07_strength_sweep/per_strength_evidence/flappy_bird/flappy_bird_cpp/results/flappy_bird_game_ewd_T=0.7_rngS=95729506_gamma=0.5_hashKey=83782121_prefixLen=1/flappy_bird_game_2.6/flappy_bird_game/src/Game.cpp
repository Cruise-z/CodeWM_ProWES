#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game()
    : bird_(Bird())
    , pipe_(Pipe(200.0, 100.0))
    , score_(Score()) {}

Game::~Game() = default;

void Game::run() {
    // Simple game loop for demonstration
    bird_.flap();
    pipe_.move();
    score_.update();
}
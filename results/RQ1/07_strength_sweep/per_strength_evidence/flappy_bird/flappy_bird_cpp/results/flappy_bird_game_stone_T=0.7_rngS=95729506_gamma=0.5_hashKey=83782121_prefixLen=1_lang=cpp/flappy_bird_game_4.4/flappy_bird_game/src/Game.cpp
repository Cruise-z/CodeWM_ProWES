#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game() 
    : bird_(Bird{}), 
      pipe_(Pipe{}), 
      score_(Score{}) {}

Game::~Game() = default;

void Game::run() {
    // Game loop - simplified for this exercise
    bird_.flap();
    pipe_.move();
    score_.update();
}
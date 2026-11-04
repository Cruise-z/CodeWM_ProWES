#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Basic game loop
    bird.flap();
    pipe.move();
    score.update();
}
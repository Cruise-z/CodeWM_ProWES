#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop
    // For this protocol test, we'll just call the methods to ensure they work
    bird.flap();
    bird.fall();
    pipe.move();
    score.update();
}
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just call the methods to demonstrate functionality
    bird.flap();
    pipe.move();
    score.update();
}
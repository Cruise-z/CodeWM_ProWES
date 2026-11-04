#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop logic
    // For now, we'll just demonstrate the basic orchestration
    bird.flap();  // Example of calling bird functionality
    pipe.move();  // Example of calling pipe functionality
    score.update();  // Example of calling score functionality
}
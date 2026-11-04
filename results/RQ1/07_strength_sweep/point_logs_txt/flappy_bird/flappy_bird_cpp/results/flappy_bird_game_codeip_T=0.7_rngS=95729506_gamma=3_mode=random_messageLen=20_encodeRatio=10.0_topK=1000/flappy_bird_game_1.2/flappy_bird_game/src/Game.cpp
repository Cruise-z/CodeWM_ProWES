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
    // For now, we'll just demonstrate the basic orchestration
    
    // Example of basic orchestration:
    // 1. Bird flap action
    bird.flap();
    
    // 2. Pipe movement
    pipe.move();
    
    // 3. Score update
    score.update();
}
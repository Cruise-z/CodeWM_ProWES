#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the orchestration of components
    
    // Example usage of the components
    bird.flap();
    bird.fall();
    
    pipe.move();
    pipe.generate();
    
    score.update();
}
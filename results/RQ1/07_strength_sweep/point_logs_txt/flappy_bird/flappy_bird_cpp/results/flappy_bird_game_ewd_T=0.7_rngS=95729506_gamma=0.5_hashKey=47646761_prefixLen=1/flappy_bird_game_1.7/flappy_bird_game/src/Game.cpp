#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game execution loop
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the interaction between components
    
    // Simulate some bird movement
    bird.flap();
    bird.fall();
    
    // Simulate pipe movement
    pipe.move();
    pipe.generate();
    
    // Update score
    score.update();
}
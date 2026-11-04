#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the game loop logic
    // For now, we'll just call the individual methods to demonstrate
    // the orchestration between components
    
    // Example usage of the components
    bird.flap();
    pipe.move();
    score.update();
}
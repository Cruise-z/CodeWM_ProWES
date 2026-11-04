#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird_(b), pipe_(p), score_(s) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For this exercise, we'll keep it simple and just demonstrate
    // that the objects can be manipulated
    
    // Example usage of the components
    bird_.flap();
    pipe_.move();
    score_.update();
}
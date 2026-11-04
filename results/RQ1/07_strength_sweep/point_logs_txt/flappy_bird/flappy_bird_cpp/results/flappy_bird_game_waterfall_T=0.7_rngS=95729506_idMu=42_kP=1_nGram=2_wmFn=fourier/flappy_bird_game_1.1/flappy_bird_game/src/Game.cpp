#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird_(b), pipe_(p), score_(s) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Game loop - simplified for this exercise
    // In a real implementation, this would contain the main game loop
    // with updates, rendering, and input handling
    
    // For now, we'll just demonstrate calling the methods
    bird_.flap();
    pipe_.move();
    score_.update();
}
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
    // For now, we'll just demonstrate the orchestration by calling methods
    bird_.flap();
    bird_.fall();
    pipe_.move();
    pipe_.generate();
    score_.update();
}
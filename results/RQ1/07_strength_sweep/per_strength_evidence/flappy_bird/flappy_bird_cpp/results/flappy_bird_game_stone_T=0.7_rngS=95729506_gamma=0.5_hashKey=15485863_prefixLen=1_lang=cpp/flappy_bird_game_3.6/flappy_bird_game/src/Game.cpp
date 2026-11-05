#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& bird, Pipe& pipe, Score& score) 
    : bird_(bird), pipe_(pipe), score_(score) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the interaction between components
    bird_.flap();   // Bird flaps
    pipe_.move();   // Pipe moves
    score_.update(); // Score updates
}
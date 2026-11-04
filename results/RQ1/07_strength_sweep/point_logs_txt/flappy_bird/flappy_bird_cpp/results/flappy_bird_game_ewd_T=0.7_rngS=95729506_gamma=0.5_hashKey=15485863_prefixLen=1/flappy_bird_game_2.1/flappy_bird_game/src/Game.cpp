#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor initializes references to the game components
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Destructor - default implementation is sufficient
Game::~Game() = default;

// Main game loop
void Game::run() {
    // In a real implementation, this would contain the game loop logic
    // For now, we'll just demonstrate the interaction between components
    bird.flap();     // Bird flaps
    pipe.move();     // Pipe moves
    score.update();  // Score updates
}
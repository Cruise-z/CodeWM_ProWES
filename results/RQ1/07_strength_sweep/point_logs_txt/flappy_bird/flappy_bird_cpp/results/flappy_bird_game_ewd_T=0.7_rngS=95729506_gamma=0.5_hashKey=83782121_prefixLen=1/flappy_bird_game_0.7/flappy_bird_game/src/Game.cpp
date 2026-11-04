#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor initializes references to the game components
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Destructor
Game::~Game() = default;

// Run method orchestrates the game loop
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    bird.flap();  // Bird flaps
    pipe.move();  // Pipe moves
    score.update();  // Score updates
}
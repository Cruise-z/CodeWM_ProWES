#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Example of how the components might interact:
    bird.flap();  // Bird flaps
    pipe.move();  // Pipe moves
    score.update();  // Score updates
}
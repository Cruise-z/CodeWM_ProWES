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
    // For this exercise, we'll just demonstrate the orchestration
    
    // Example usage of the components
    bird.flap();
    pipe.move();
    score.update();
}
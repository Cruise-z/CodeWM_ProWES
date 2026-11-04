#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Game loop - in a real implementation this would have proper game logic
    // For this simplified version, we just demonstrate the orchestration
    
    // Example of orchestrating the components
    bird.flap();
    pipe.move();
    score.update();
}
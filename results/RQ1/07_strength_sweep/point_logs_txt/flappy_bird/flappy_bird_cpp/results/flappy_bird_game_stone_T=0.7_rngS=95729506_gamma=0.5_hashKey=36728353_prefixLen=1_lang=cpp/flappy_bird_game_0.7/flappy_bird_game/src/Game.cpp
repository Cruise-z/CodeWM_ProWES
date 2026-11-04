#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Game loop
    while (true) {
        // Handle bird flapping
        bird.flap();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Break condition for demo purposes
        // In a real implementation, this would check game state
        break;
    }
}
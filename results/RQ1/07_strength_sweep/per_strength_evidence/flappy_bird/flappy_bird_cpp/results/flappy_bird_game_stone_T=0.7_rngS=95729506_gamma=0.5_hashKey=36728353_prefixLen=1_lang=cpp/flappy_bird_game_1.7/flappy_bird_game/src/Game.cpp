#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Game loop
    while (true) {
        // Update bird physics
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score when bird passes pipe
        if (pipe.hasPassed(bird.getPosition())) {
            score.update();
        }
        
        // Check for collisions or game over conditions
        // This is a simplified version - in a real implementation,
        // you would check for collisions with pipes or ground
        
        // Break condition for this simple demo
        // In a real game, this would be replaced with proper game state checking
        break;
    }
}
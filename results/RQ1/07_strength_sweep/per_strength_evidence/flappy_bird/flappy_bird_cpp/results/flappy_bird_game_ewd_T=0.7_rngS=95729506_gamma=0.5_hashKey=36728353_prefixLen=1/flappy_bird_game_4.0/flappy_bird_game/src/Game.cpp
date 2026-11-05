#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

void Game::run() {
    // Main game loop
    while (true) {
        // Update bird position
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Check for game over conditions (simplified)
        // In a real implementation, this would check collisions and other conditions
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game over detection
        break;
    }
}
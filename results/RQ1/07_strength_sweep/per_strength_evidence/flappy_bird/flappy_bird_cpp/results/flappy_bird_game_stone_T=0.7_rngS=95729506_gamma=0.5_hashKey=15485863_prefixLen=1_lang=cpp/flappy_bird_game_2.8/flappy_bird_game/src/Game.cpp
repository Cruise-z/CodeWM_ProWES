#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Initialize game components
    bird.flap();  // Initial flap to start the game
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {  // Simple loop for demonstration
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            pipe.reset(400.0f);  // Reset pipe to the right
        }
        
        // Update score when pipe passes
        score.update();
        
        // Simple collision check (basic implementation)
        if (bird.getPosition() > 300.0f) {  // Basic ground collision
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Display current state (for demonstration)
        std::cout << "Bird Position: " << bird.getPosition() 
                  << ", Pipe X: " << pipe.getX() 
                  << ", Score: " << score.getScore() << std::endl;
    }
}
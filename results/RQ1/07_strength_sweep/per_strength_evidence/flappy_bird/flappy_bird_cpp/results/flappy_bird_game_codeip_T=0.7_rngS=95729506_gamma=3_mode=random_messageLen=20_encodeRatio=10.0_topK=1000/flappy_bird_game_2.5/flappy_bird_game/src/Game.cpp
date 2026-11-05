#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Initialize game components
    bird.flap();  // Start with a flap to give initial upward momentum
    pipe.generate();  // Generate initial pipe
    
    // Game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        score.update();  // Update score (simple increment for demo)
        
        // Simple collision detection (just for demonstration)
        if (i == 5) {  // Simulate collision at step 5
            std::cout << "Game Over!" << std::endl;
            break;
        }
    }
}
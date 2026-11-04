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
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 game ticks
        // Update bird position
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Check if pipe needs to be regenerated
        if (pipe.get_x_position() < -80) {
            pipe.generate();
        }
        
        // Update score when bird passes a pipe
        if (!pipe.get_passed() && pipe.get_x_position() < 0) {
            score.update();
            pipe.generate(); // Generate new pipe after scoring
        }
        
        // Simple collision detection (just for demonstration)
        if (bird.get_y_position() > 500 || bird.get_y_position() < 0) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
    }
}
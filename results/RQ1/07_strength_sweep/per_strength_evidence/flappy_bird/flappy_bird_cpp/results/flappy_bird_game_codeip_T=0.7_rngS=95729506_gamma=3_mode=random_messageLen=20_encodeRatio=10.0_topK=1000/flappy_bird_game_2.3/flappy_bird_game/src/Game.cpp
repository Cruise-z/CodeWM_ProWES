#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird_(b), pipe_(p), score_(s) {}

void Game::run() {
    // Initialize game objects
    bird_.flap();  // Start with a flap to give initial upward momentum
    pipe_.generate();
    
    // Game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        bird_.fall();  // Apply gravity
        pipe_.move();  // Move pipes
        score_.update();  // Update score
        
        // Simple collision detection (placeholder logic)
        if (bird_.get_y_position() > 500 || bird_.get_y_position() < 0) {
            std::cout << "Game Over: Bird hit ground or ceiling" << std::endl;
            break;
        }
        
        // Check if bird passed a pipe
        if (pipe_.get_passed()) {
            score_.update();
        }
    }
}
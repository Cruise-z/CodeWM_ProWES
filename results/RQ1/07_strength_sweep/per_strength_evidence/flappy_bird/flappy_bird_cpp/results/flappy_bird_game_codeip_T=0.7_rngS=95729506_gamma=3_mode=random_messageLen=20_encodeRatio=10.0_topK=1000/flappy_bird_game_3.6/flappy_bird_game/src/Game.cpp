#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird_(b), pipe_(p), score_(s) {}

// Main game loop implementation
void Game::run() {
    // Initialize game state
    bool game_over = false;
    
    // Main game loop
    while (!game_over) {
        // Update bird physics
        bird_.fall();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Check for collisions or game over conditions
        // In a real implementation, this would check for:
        // - Bird hitting ground or ceiling
        // - Bird colliding with pipes
        // - Pipes going off screen
        
        // Simple placeholder for game over condition
        if (bird_.getPosition() <= 0 || bird_.getPosition() >= 600) {
            game_over = true;
        }
        
        // Reset pipes when they go off screen
        if (pipe_.isOffScreen()) {
            pipe_.generate();
        }
        
        // Check if bird passed the pipe
        if (!pipe_.hasPassed() && pipe_.getX() < 100) { // Assuming bird starts at x=100
            pipe_.setPassed(true);
            score_.update(); // Increment score when passing a pipe
        }
        
        // Small delay to control game speed (for console version)
        // In actual implementation, this would use proper timing mechanisms
        // std::this_thread::sleep_for(std::chrono::milliseconds(100));
    }
    
    // Print final score
    std::cout << "Game Over! Final Score: " << score_.getValue() << std::endl;
}
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // Initialize game components
    bird = Bird();
    pipe = Pipe();
    score = Score();
    
    // Main game loop
    bool game_over = false;
    while (!game_over) {
        // Handle bird flapping
        bird.flap();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Check for collisions or game over conditions
        // This is a simplified version - in a real game, you'd check
        // collision between bird and pipes, and bird falling out of bounds
        
        // For this exercise, we'll just simulate a simple loop
        // In a real implementation, this would contain actual game logic
        // and conditions to break the loop when game ends
        
        // Break condition for demo purposes
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) { // Simulate game ending after 100 frames
            game_over = true;
        }
    }
    
    std::cout << "Game Over! Final score: " << score.get_points() << std::endl;
}
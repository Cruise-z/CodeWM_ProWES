#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation - main game loop
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Initialize game state
    // In a real implementation, this would set up the game world
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps for demo
        // Update tank position
        tank_->move();
        
        // Fire projectile every 3 steps
        if (i % 3 == 0) {
            // Create projectile from tank
            projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 1.0f, 1.0f);
            
            // Move projectile
            projectile_->move();
            
            // Check for collisions (simplified for demo)
            if (projectile_ && i > 0) {
                // Create a test projectile for collision detection
                Projectile test_projectile(1.0f, 1.0f, 0.0f, 0.0f);
                
                // Check collision
                if (projectile_->check_collision(test_projectile)) {
                    // Update score when collision occurs
                    score_->update();
                }
            }
        }
        
        // Display current state (for demo purposes)
        std::cout << "Tank position: (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
        if (projectile_) {
            std::cout << "Projectile position: (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        }
        std::cout << "Score: " << score_->get_score() << "\n";
        std::cout << "---\n";
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << "\n";
}
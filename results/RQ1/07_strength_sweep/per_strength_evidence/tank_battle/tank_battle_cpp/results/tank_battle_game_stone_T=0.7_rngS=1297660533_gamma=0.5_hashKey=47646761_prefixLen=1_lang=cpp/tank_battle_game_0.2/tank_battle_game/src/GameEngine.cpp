#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(1.0f, 0.0f);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        
        // Fire projectile
        projectile_ = tank_->fire().release(); // Release ownership to raw pointer for simplicity
        
        if (projectile_) {
            // Move projectile
            projectile_->move(2.0f, 0.0f);
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
            
            // Check collision (simplified test case)
            Tank test_tank(2.0f, 0.0f); // Tank at projectile's destination
            if (projectile_->check_collision(test_tank)) {
                score_->update();
                std::cout << "Collision detected! Score updated." << std::endl;
            }
            
            // Clean up projectile
            delete projectile_;
            projectile_ = nullptr;
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}
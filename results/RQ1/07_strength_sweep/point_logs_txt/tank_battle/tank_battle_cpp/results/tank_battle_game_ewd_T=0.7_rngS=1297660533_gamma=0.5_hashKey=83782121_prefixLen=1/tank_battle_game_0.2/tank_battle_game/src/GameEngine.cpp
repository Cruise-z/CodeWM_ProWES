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
    std::cout << "Game started!\n";
    
    // Example game loop
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(i * 10.0f, i * 10.0f);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
        
        // Fire projectile
        projectile_ = tank_->fire().release();
        if (projectile_) {
            // Move projectile
            projectile_->move_by(5.0f, 5.0f);
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
            
            // Check collision (simplified for demo)
            Tank test_tank(5.0f, 5.0f);
            if (projectile_->check_collision(test_tank)) {
                score_->update();
                std::cout << "Collision detected! Score: " << score_->get_score() << "\n";
            }
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << "\n";
    std::cout << "Game ended.\n";
}
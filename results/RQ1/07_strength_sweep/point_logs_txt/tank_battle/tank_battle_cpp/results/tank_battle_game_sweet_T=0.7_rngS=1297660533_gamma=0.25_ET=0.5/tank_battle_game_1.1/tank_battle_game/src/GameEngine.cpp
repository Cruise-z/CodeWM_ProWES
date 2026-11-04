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
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move(1.0f, 1.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire().release();
    std::cout << "Projectile fired from tank at (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Create a target tank for collision testing
        Tank target_tank(10.0f, 10.0f);
        std::cout << "Target tank at (" << target_tank.get_x() << ", " << target_tank.get_y() << ")\n";
        
        // Check collision
        bool collision = projectile_->check_collision(target_tank);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << "\n";
        
        // Update score if collision occurred
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop completed.\n";
}
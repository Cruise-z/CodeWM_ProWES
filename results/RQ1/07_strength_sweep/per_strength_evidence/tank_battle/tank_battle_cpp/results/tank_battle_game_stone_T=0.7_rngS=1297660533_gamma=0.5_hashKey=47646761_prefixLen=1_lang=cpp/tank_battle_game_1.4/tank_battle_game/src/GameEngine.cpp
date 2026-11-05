#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank at (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
        
        // Move the projectile
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision (simulated)
        Tank target_tank(5, 5);
        if (projectile_->check_collision(target_tank)) {
            std::cout << "Projectile hit target tank!\n";
            score_->update();
            std::cout << "Score updated to: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop ended.\n";
}
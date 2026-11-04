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
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Release ownership to raw pointer
    std::cout << "Projectile fired from tank position\n";
    
    // Move the projectile
    projectile_->move(5.0f, 5.0f);
    std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
    
    // Check collision (this would normally be done with multiple tanks)
    // For simplicity, we'll just simulate a collision check
    Tank other_tank(15.0f, 15.0f); // Position matches projectile after movement
    bool hit = projectile_->check_collision(other_tank);
    std::cout << "Collision detected: " << (hit ? "Yes" : "No") << "\n";
    
    // Update score if hit
    if (hit) {
        score_->update(1);
        std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
    }
    
    std::cout << "Game ended.\n";
}
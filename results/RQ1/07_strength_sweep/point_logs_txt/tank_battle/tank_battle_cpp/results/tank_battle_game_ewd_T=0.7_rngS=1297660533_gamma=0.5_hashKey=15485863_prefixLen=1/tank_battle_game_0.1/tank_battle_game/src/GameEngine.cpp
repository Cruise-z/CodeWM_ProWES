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
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with proper timing, input handling, rendering, etc.
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    
    // Fire projectile
    projectile_ = tank_->fire().release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move_by(5.0f, 5.0f);
        
        // Check collision (simplified for example)
        Tank other_tank(100.0f, 100.0f);
        if (projectile_->check_collision(other_tank)) {
            score_->update();
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}
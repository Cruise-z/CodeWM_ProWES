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
    std::cout << "Game engine started." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input processing, updating, and rendering
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        // Move the projectile
        projectile_->move();
        
        // Check for collisions (simplified example)
        // In a real implementation, this would check against multiple projectiles
        // or other game entities
        
        // Update score (example)
        score_->update();
    }
    
    std::cout << "Game engine finished." << std::endl;
}
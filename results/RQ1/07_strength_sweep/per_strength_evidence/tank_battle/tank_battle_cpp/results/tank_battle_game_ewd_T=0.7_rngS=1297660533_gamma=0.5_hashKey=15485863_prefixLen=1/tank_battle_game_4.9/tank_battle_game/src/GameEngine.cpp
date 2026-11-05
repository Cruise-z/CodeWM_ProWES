#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor implementation
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision(5)) {  // Example collision check
            score_->update(10);  // Update score on hit
        }
    }
}
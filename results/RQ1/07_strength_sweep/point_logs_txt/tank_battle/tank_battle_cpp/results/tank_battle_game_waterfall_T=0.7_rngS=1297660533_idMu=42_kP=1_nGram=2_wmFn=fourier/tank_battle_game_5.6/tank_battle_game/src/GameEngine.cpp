#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Run the main game loop
 */
void GameEngine::run() {
    // Initialize game entities
    tank_ = new Tank();
    projectile_ = nullptr;
    score_ = new Score();
    
    // Game loop
    bool game_running = true;
    while (game_running) {
        // Move tank
        tank_->move(10, 20);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        // Move projectile
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check collision with tank
            Tank target_tank;
            target_tank.move(0, 1);
            if (projectile_->check_collision(target_tank)) {
                // Update score when collision occurs
                score_->update(100);
            }
        }
        
        // Break after one iteration for simplicity
        game_running = false;
    }
    
    // Clean up dynamically allocated memory
    delete tank_;
    delete projectile_;
    delete score_;
}
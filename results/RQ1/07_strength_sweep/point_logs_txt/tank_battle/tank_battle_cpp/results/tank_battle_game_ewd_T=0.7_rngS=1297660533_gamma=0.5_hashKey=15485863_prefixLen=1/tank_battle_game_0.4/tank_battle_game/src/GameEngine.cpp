#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the game loop which handles tank movement,
 * projectile firing and movement, collision detection, and scoring.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision with a target tank (at position 10, 10)
        Tank target_tank(10, 10);
        bool hit = projectile_->check_collision(target_tank);
        std::cout << "Collision detected: " << (hit ? "YES" : "NO") << "\n";
        
        if (hit) {
            // Update score if collision occurred
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop ended.\n";
}
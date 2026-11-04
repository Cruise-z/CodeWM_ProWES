#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
      projectile_(new Projectile(0, 0, 0, 0)),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It coordinates between all game entities.
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(10, 0);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        
        // Fire projectile
        // In a real implementation, this would create a new projectile
        // For now, we'll just reset and reuse the existing one
        projectile_->~Projectile();
        new (projectile_) Projectile(tank_->get_x(), tank_->get_y(), 5, 0);
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check collision
        if (projectile_->check_collision(*tank_)) {
            std::cout << "Projectile hit tank!" << std::endl;
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}
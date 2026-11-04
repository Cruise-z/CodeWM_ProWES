#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain more complex game logic
    // and potentially a condition to exit the loop
    
    // Move tank
    tank_->move(10, 10);
    
    // Fire projectile
    projectile_ = tank_->fire(20, 20).release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        
        // Check collision (this would typically happen in a more complex loop)
        Tank target_tank(20, 20);
        if (projectile_->check_collision(target_tank)) {
            score_->update(100);  // Update score when tank is destroyed
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}
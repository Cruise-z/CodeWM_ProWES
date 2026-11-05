#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank to a new position
    tank_->move(5.0f, 5.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Release ownership to raw pointer
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(10.0f, 10.0f);
    }
    
    // Check for collisions (this is just a simulation - real implementation would be more complex)
    if (projectile_) {
        // Create a test tank at the projectile's position to simulate collision
        Tank test_tank(10.0f, 10.0f);
        bool collision = projectile_->check_collision(test_tank);
        
        if (collision) {
            score_->update();
        }
    }
    
    std::cout << "Game loop completed.\n";
    std::cout << "Final score: " << score_->get_score() << "\n";
    std::cout << "Tanks destroyed: " << score_->get_destroyed_tanks() << "\n";
}
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score systems.
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move(1, 1);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Transfer ownership to raw pointer
    std::cout << "Projectile fired from tank\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(2, 2);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision with a new tank at position (3, 3)
        Tank other_tank(3, 3);
        bool collision = projectile_->check_collision(other_tank);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << "\n";
        
        // Update score if collision occurs
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop finished.\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}
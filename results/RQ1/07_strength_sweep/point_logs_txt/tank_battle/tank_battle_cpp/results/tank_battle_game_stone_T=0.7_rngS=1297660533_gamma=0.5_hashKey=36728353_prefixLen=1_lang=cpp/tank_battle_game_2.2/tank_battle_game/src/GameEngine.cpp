#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game execution by managing the lifecycle
 * of game entities and coordinating their interactions.
 */
void GameEngine::run() {
    // Initialize the game
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Move the tank to a starting position
    tank_->move(0, 0);
    
    // Fire a projectile from the tank
    projectile_ = new Projectile(0, 0, 10, 10);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision
    if (projectile_->check_collision(10, 10)) {
        // Update the score when projectile hits target
        score_->update();
        std::cout << "Target hit! Score updated." << std::endl;
    }
    
    // Print final score
    std::cout << "Final Score: " << score_->get_score() << std::endl;
    std::cout << "Tanks Destroyed: " << score_->get_tanks_destroyed() << std::endl;
    
    std::cout << "Game Over." << std::endl;
}
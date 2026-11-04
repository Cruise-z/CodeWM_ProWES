#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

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
 */
void GameEngine::run() {
    // Initialize the game
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Example game logic
    tank_->move(10, 10);
    projectile_ = tank_->fire();
    projectile_->move();
    
    // Check for collisions
    if (projectile_ && projectile_->check_collision(11, 11)) {
        score_->update(1);
    }
    
    // Display score
    std::cout << "Current score: " << score_->get_score() << std::endl;
    
    std::cout << "Game ended." << std::endl;
}
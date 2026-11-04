#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 * 
 * Initializes the game engine with default settings and creates
 * the necessary game entities.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile(0, 0, 5, 5)), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 * 
 * Cleans up any resources managed by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and scoring updates.
 * This method will continue running until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Simulate a simple game loop
    for (int i = 0; i < 5; ++i) {
        update_tank();
        update_projectile();
        check_collisions();
        
        std::cout << "Round " << (i+1) << " completed.\n";
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << "\n";
}

/**
 * @brief Update the tank's state.
 * 
 * Moves the tank and handles firing logic.
 */
void GameEngine::update_tank() {
    // Move tank to a new position
    tank_->move(10 + (rand() % 10), 10 + (rand() % 10));
    
    // Fire projectile at random position
    projectile_ = new Projectile(
        tank_->get_position().first, 
        tank_->get_position().second, 
        5, 5
    );
}

/**
 * @brief Update the projectile's state.
 * 
 * Moves the projectile and checks for collisions.
 */
void GameEngine::update_projectile() {
    projectile_->move();
}

/**
 * @brief Check for collisions between entities.
 * 
 * Detects when projectiles collide with targets and updates the score accordingly.
 */
void GameEngine::check_collisions() {
    // Simple collision detection - if projectile reaches certain point, consider it a hit
    auto pos = projectile_->get_position();
    if (pos.first > 50 && pos.second > 50) {
        score_->update(100);
        std::cout << "Hit detected! Score updated.\n";
    }
}
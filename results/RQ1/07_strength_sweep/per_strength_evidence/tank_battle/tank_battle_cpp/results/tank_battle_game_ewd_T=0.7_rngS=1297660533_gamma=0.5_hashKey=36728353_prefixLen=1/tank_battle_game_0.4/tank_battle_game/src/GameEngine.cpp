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
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    std::cout << "Tank moved to position: " << tank_->get_position() << "\n";
    
    // Fire a projectile
    int fire_position = tank_->fire();
    std::cout << "Projectile fired from position: " << fire_position << "\n";
    
    // Move the projectile
    projectile_->move();
    std::cout << "Projectile moved to position: " << projectile_->get_position() << "\n";
    
    // Check for collision
    bool hit = projectile_->check_collision(tank_->get_position());
    if (hit) {
        std::cout << "Projectile hit the tank!\n";
        score_->update(100);
        std::cout << "Score updated to: " << score_->get_score() << "\n";
    } else {
        std::cout << "No collision detected.\n";
    }
    
    std::cout << "Game loop finished.\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}
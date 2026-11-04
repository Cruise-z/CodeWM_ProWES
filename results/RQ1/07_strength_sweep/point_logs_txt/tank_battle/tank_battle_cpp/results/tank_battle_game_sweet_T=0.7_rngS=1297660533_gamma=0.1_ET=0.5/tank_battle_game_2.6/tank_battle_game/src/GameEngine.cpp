#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize game entities
    tank_ = new Tank(0.0f, 0.0f);
    projectile_ = new Projectile();
    score_ = new Score();
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    // Clean up game entities
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It handles updating game entities and managing
 * game flow.
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game, this would contain more complex logic
    // for handling input, updating game state, rendering, etc.
    
    // For now, we'll just demonstrate the basic flow
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    Projectile* fired_projectile = tank_->fire();
    
    // Move the projectile
    if (fired_projectile != nullptr) {
        fired_projectile->move();
    }
    
    // Check collision (example)
    if (fired_projectile != nullptr) {
        Projectile other_projectile(15.0f, 15.0f, 1.0f, 1.0f);
        bool collision = fired_projectile->check_collision(other_projectile);
        
        if (collision) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
}
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object.
 * 
 * Initializes the game engine with default settings and creates the necessary
 * game objects (tank, projectile, score).
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroys the GameEngine object.
 * 
 * Cleans up any resources held by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, handling
 * input, rendering, and managing interactions between game objects.
 */
void GameEngine::run() {
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input handling, updates, rendering, etc.
    
    // For now, we'll just demonstrate the interaction between components
    tank_->move(10, 10);
    projectile_ = tank_->fire();
    if (projectile_) {
        projectile_->move(15, 15);
        score_->update(100);
    }
}
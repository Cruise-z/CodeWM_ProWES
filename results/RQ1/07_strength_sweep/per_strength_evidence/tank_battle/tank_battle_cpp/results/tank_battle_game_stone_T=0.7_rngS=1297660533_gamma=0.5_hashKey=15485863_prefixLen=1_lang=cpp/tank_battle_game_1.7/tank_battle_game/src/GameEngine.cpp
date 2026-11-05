#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object.
 * 
 * Initializes the game engine with default settings and creates
 * the necessary game entities.
 */
GameEngine::GameEngine()
    : tank_(std::make_unique<Tank>()),
      projectile_(std::make_unique<Projectile>(0, 0)),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Destroys the GameEngine object.
 * 
 * Cleans up any resources managed by the game engine.
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state,
 * handling user input, rendering, and managing game events.
 * 
 * @throws std::exception if an error occurs during game execution.
 */
void GameEngine::run() {
    // Example game loop implementation
    std::cout << "Starting game loop..." << std::endl;
    
    // Move tank
    tank_->move(10, 10);
    
    // Fire projectile
    auto projectile = tank_->fire();
    
    // Move projectile
    if (projectile) {
        projectile->move(20, 20);
    }
    
    // Update score
    score_->update(100);
    
    std::cout << "Game loop completed. Current score: " << score_->get_score() << std::endl;
}
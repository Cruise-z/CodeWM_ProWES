/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the
 * main game loop and manages the interaction between game entities.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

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
 * This method executes the primary game loop which handles
 * updating game state, processing input, and rendering.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move();
    
    // Fire the tank
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // Update the score
    score_->update();
}
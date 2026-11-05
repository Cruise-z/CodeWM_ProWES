/*
 * GameEngine.cpp
 *
 * This file implements the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling,
 * and scoring.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {
}

/**
 * Destructor for GameEngine
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * Runs the main game loop
 *
 * This method controls the flow of the game, including updating
 * game state, handling input, and rendering (if applicable).
 */
void GameEngine::run() {
    // In a full implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // Update the score
    score_->update();
}
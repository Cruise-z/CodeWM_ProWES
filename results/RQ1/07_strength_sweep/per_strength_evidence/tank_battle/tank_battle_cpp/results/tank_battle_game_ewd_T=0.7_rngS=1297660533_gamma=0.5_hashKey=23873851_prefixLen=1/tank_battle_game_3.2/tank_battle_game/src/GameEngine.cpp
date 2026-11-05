/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the main game loop
 * and manages the interaction between game entities like Tank, Projectile, and Score.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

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
 * This method controls the flow of the game, including updating game state,
 * handling user input, rendering (if applicable), and managing game objects.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // Update the score (this would typically be called when a collision occurs)
    score_->update();
}
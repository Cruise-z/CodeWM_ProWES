#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor initializes the game components
GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank();
    projectile = new Projectile();
    score = new Score();
}

// Destructor cleans up the allocated memory
GameEngine::~GameEngine() {
    delete tank;
    delete projectile;
    delete score;
}

// Run method orchestrates the game loop
void GameEngine::run() {
    // Move the tank
    tank->move();
    
    // Fire the tank (creates a projectile)
    tank->fire();
    
    // Move the projectile
    projectile->move();
    
    // Check for collisions
    if (projectile->check_collision()) {
        // Update score if collision occurs
        score->update();
    }
}
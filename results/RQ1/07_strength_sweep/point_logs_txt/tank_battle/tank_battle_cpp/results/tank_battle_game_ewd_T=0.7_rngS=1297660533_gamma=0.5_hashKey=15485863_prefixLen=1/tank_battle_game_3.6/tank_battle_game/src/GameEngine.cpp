#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor initializes the game components
GameEngine::GameEngine() : tank(new Tank()), projectile(new Projectile()), score(new Score()) {}

// Destructor cleans up dynamically allocated memory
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
        // Update score when collision occurs
        score->update();
    }
}
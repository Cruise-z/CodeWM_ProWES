#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor initializes the game components
GameEngine::GameEngine() : tank(new Tank()), projectile(nullptr), score(new Score()) {}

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
    
    // Fire a projectile
    projectile = tank->fire();
    
    // Move the projectile
    if (projectile != nullptr) {
        projectile->move();
        
        // Check for collision
        if (projectile->check_collision(1)) {
            // Update score when collision occurs
            score->update(10);
        }
    }
}
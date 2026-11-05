#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor initializes the game components
GameEngine::GameEngine() : tank(new Tank()), projectile(nullptr), score(new Score()) {}

// Destructor cleans up dynamically allocated memory
GameEngine::~GameEngine() {
    delete tank;
    delete score;
    delete projectile;
}

// Run method orchestrates the game loop
void GameEngine::run() {
    // Initialize the tank at position (0, 0)
    tank->move(0, 0);
    
    // Create a projectile moving right from position (0, 0)
    projectile = new Projectile(0, 0, 1, 0);
    
    // Move the projectile
    projectile->move();
    
    // Check for collision between projectile and tank
    if (projectile->check_collision(*tank)) {
        // Update score when collision occurs
        score->update();
    }
}
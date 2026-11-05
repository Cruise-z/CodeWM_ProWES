#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Constructor initializes the game engine with new instances of tank, projectile, and score
GameEngine::GameEngine() : tank(new Tank()), projectile(new Projectile(0, 0)), score(new Score()) {}

// Destructor cleans up dynamically allocated memory
GameEngine::~GameEngine() {
    delete tank;
    delete projectile;
    delete score;
}

// Run method orchestrates the game loop
void GameEngine::run() {
    // Move the tank
    tank->move(1, 0);
    
    // Fire a projectile from the tank's position
    // In a real implementation, this would involve creating a new projectile
    // For now, we'll just move our existing projectile
    projectile->move();
    
    // Check for collisions between projectile and tank
    if (projectile->check_collision(*tank)) {
        // Update score when collision occurs
        score->update();
    }
}
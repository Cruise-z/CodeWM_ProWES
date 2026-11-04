#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine(Tank& t, Projectile& p, Score& s) 
    : tank(t), projectile(p), score(s) {}

GameEngine::~GameEngine() {}

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Initialize game objects
    tank.move(0, 0);  // Set initial position
    
    // Create a projectile
    Projectile proj(0, 0, 1, 0);  // Start at (0,0), move right
    
    // Move projectile
    proj.move();
    
    // Check collision
    if (proj.check_collision(tank)) {
        score.update();
    }
    
    std::cout << "Game ended. Final score: " << score.get_score() << std::endl;
}
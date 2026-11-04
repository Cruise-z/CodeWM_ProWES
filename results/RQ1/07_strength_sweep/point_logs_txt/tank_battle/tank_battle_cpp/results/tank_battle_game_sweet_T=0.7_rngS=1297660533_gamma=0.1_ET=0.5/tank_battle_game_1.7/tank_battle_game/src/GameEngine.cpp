#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() 
    : tank_(Tank(0.0f, 0.0f)), 
      projectile_(Projectile(0.0f, 0.0f, 0.0f, 0.0f)), 
      score_(Score()) {}

// Run method implementation
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_.move(1.0f, 1.0f);
        
        // Fire projectile
        Projectile proj = tank_.fire();
        
        // Move projectile
        proj.move();
        
        // Check collision (simplified for example)
        if (proj.check_collision(Projectile(2.0f, 2.0f, 0.0f, 0.0f))) {
            score_.update(100);
        }
    }
    
    std::cout << "Game ended. Final score: " << score_.get_score() << std::endl;
}
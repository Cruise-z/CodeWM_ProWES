#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(0.0f, 0.0f), projectile_(0.0f, 0.0f), score_() {}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with continuous updates, input handling, rendering, etc.
    
    // For now, we'll demonstrate the basic interaction
    tank_.move(1.0f, 1.0f);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")\n";
    
    auto projectile = tank_.fire();
    if (projectile) {
        projectile->move(2.0f, 2.0f);
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")\n";
        
        // Simple collision test
        Tank enemy_tank(3.0f, 3.0f);
        if (projectile->check_collision(enemy_tank)) {
            std::cout << "Projectile hit enemy tank!\n";
            score_.update();
            std::cout << "Score updated. Current score: " << score_.get_score() << "\n";
        }
    }
    
    std::cout << "Game loop ended.\n";
}
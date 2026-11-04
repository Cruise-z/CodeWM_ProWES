#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>(10, 10)),
      rules_(std::make_unique<Rules>()) {
    // Initialize food position
    food_->generate(map_->getWidth(), map_->getHeight());
}

void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_->draw();
        snake_->draw();  // This would need to be implemented in Snake class
        food_->draw();   // This would need to be implemented in Food class
        
        // Process user input (simplified for this example)
        // In a real implementation, this would handle keyboard input
        
        // Move the snake
        snake_->move(Direction::RIGHT);  // This would be determined by user input
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            food_->generate(map_->getWidth(), map_->getHeight());
        }
        
        // Update game state
        rules_->updateGameState(*snake_, *food_, *map_);
        
        // Small delay to control game speed
        usleep(500000);  // 0.5 seconds
    }
}
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map()),
      rules_(Rules()) {}

void Game::run() {
    // Initialize game state
    snake_.setPosition({10, 10});  // Set initial snake position
    food_.generate(map_.getWidth(), map_.getHeight());  // Generate initial food
    
    bool gameRunning = true;
    while (gameRunning) {
        render();
        updateGameState();
        
        // Simple delay to control game speed (in a real implementation, this would be more sophisticated)
        // For now, we'll just continue immediately
    }
}

void Game::updateGameState() {
    // Move the snake
    snake_.move();
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        food_.consume();
        food_.generate(map_.getWidth(), map_.getHeight());
    }
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
        std::cout << "Game Over! Snake collided." << std::endl;
        // In a real implementation, this would end the game
    }
}

void Game::render() {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the map
    map_.draw();
    
    // Draw the snake and food (simplified visualization)
    std::cout << "Snake Position: (" << snake_.getPosition().first 
              << ", " << snake_.getPosition().second << ")" << std::endl;
    std::cout << "Food Position: (" << food_.getPosition().first 
              << ", " << food_.getPosition().second << ")" << std::endl;
}
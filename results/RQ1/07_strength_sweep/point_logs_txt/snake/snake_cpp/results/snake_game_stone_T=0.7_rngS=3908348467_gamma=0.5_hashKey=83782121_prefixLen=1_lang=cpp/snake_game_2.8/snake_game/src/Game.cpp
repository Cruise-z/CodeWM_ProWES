#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling appropriate methods
 * on game components in the correct sequence.
 */
void Game::run() {
    // Initialize game state
    snake_->setPosition(5, 5);
    food_->generate(map_->getWidth(), map_->getHeight());
    
    bool gameRunning = true;
    while (gameRunning) {
        // Draw the game state
        std::cout << "Drawing game state..." << std::endl;
        
        // Move the snake
        snake_->move();
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_, snake_->getX(), snake_->getY())) {
            std::cout << "Game Over: Collision detected!" << std::endl;
            gameRunning = false;
            break;
        }
        
        // Check for food consumption
        bool hasEaten = false;
        if (rules_->checkFoodConsumption(*snake_, food_->getX(), food_->getY())) {
            snake_->grow();
            food_->generate(map_->getWidth(), map_->getHeight());
            hasEaten = true;
        }
        
        // Update game state
        gameRunning = rules_->updateGameState(*snake_, food_->getX(), food_->getY(), hasEaten);
        
        // Simple delay for demonstration purposes
        // In a real game, this would be replaced with proper game loop timing
        std::cout << "Snake length: " << snake_->getLength() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}

Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game object.
 * Initializes all game components: snake, food, map, and rules.
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()) {
}

/**
 * @brief Runs the main game loop.
 * Coordinates the game flow by updating snake position, checking collisions,
 * handling food consumption, and drawing the game state.
 */
void Game::run() {
    // Initialize game state
    snake_->setPosition({10, 10});  // Start snake in the middle
    food_->generate(map_->getWidth(), map_->getHeight());  // Generate initial food
    
    bool gameRunning = true;
    while (gameRunning) {
        // Draw the current game state
        map_->draw();
        snake_->move();  // Move the snake
        
        // Check for collisions with boundaries
        if (rules_->checkCollision(*snake_, *map_)) {
            gameRunning = false;
            break;
        }
        
        // Check if snake ate food
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();  // Grow the snake
            food_->consume();  // Mark food as consumed
            food_->generate(map_->getWidth(), map_->getHeight());  // Generate new food
        }
        
        // Update game state (could include score, etc.)
        gameRunning = rules_->updateGameState(*snake_, *food_, *map_);
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}

/**
 * @brief Destructor for Game class.
 * Cleans up dynamically allocated resources.
 */
Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}
#include "Game.h"
#include <iostream>

Game::Game() 
    : snake_(), 
      food_(), 
      map_(), 
      rules_() {
    // Initialize food position
    food_.generate(map_);
}

void Game::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would handle input, update game state,
    // and render the game until game over condition
    
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Draw initial state
    map_.draw();
    
    // Example of game logic execution
    // Move snake
    snake_.move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
        std::cout << "Game Over! Collision detected." << std::endl;
        return;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
        snake_.grow();
        food_.generate(map_);
        std::cout << "Food consumed! Snake grew." << std::endl;
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Draw updated state
    map_.draw();
    
    std::cout << "Game ended." << std::endl;
}
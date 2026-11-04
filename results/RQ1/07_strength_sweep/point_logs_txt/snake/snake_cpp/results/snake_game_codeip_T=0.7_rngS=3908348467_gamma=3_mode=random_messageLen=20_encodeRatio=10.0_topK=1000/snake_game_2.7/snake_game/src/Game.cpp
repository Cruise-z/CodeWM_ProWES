#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
}

void Game::run() {
    std::cout << "Starting Snake Game...\n";
    
    // Generate initial food
    food_.generate();
    
    // Main game loop
    while (true) {
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Get user input (simplified for this example)
        // In a real implementation, this would handle actual input
        std::cout << "Enter command (w/a/s/d to move, q to quit): ";
        char input;
        std::cin >> input;
        
        // Process input
        switch (input) {
            case 'w':
                snake_.move(Direction::UP);
                break;
            case 's':
                snake_.move(Direction::DOWN);
                break;
            case 'a':
                snake_.move(Direction::LEFT);
                break;
            case 'd':
                snake_.move(Direction::RIGHT);
                break;
            case 'q':
                std::cout << "Game Over!\n";
                return;
            default:
                std::cout << "Invalid input. Use w/a/s/d to move.\n";
                continue;
        }
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.check_collision(snake_.get_position(), map_)) {
            std::cout << "Game Over! Snake hit the wall.\n";
            break;
        }
        
        // Check for self collision
        if (snake_.check_self_collision()) {
            std::cout << "Game Over! Snake collided with itself.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_.get_position(), food_.get_position())) {
            snake_.grow();
            food_.consume();
            food_.generate();
        }
    }
}
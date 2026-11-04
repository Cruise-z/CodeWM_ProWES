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
        // In a real implementation, this would handle input, update game state,
        // check collisions, etc. For this simplified version, we'll just show
        // the basic structure
        
        // Move snake (in a real game, this would be based on user input)
        snake_.move(Direction::RIGHT);
        
        // Check for collisions
        Position head_pos = snake_.get_position();
        if (rules_.check_collision(head_pos, map_)) {
            std::cout << "Game Over! Snake hit the wall.\n";
            break;
        }
        
        // Check if snake ate food
        if (rules_.check_food_consumption(head_pos, food_)) {
            snake_.grow();
            food_.generate();
        }
        
        // Check self collision
        if (snake_.check_self_collision()) {
            std::cout << "Game Over! Snake collided with itself.\n";
            break;
        }
        
        // In a real implementation, we would draw the game state here
        // For now, we'll just show some debug info
        std::cout << "Snake length: " << snake_.get_length() << "\n";
        std::cout << "Food position: (" << food_.get_position().x << ", " 
                  << food_.get_position().y << ")\n";
        std::cout << "Snake head position: (" << head_pos.x << ", " 
                  << head_pos.y << ")\n";
        
        // Simple delay to make the output readable
        // In a real game, this would be replaced with proper game loop timing
        for (volatile int i = 0; i < 10000000; ++i) {}
        
        // Break after a few iterations for demo purposes
        static int iterations = 0;
        if (++iterations > 5) {
            break;
        }
    }
    
    std::cout << "Game ended.\n";
}
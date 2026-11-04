#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
}

void Game::run() {
    // Generate initial food
    food_.generate();
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Get user input (simplified for this example)
        char input;
        std::cin.get(input);
        
        // Process input
        switch (input) {
            case 'w': snake_.move(Direction::UP); break;
            case 's': snake_.move(Direction::DOWN); break;
            case 'a': snake_.move(Direction::LEFT); break;
            case 'd': snake_.move(Direction::RIGHT); break;
            case 'q': return; // Quit game
            default: break;
        }
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.check_collision(snake_.get_position(), map_)) {
            std::cout << "Game Over!" << std::endl;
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
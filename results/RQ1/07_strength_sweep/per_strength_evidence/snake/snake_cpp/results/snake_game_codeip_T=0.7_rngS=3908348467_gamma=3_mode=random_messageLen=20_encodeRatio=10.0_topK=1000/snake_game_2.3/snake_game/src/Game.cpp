#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_(snake_, food_, map_),
      is_game_over_(false) {}

void Game::run() {
    std::cout << "Starting Snake Game...\n";
    
    while (!is_game_over_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Get user input (simplified - in a real game this would be more complex)
        char input;
        std::cout << "Enter direction (w/a/s/d) or q to quit: ";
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
                is_game_over_ = true;
                break;
            default:
                std::cout << "Invalid input. Use w/a/s/d to move.\n";
                continue;
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            is_game_over_ = true;
            std::cout << "Game Over! Snake collided with wall or itself.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.generate();
        }
        
        // Update game state
        auto new_state = rules_.update_game_state(snake_, food_, map_);
        if (new_state == GameState::GAME_OVER) {
            is_game_over_ = true;
            std::cout << "Game Over!\n";
        }
    }
    
    std::cout << "Thanks for playing!\n";
}
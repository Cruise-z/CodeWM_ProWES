#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_(),
      game_over_(false) {
    // Initialize food at a valid position
    food_.generate(map_.get_width(), map_.get_height());
}

void Game::run() {
    std::cout << "Starting Snake Game...\n";
    std::cout << "Use WASD keys to control the snake.\n";
    std::cout << "Press 'q' to quit.\n";
    
    // Initial display
    display();
    
    while (!game_over_) {
        // Simple input handling (in a real implementation, you might want to use
        // a more robust input system)
        char input;
        std::cin.get(input);
        
        switch (input) {
            case 'w':
            case 'W':
                snake_.move(Direction::UP);
                break;
            case 's':
            case 'S':
                snake_.move(Direction::DOWN);
                break;
            case 'a':
            case 'A':
                snake_.move(Direction::LEFT);
                break;
            case 'd':
            case 'D':
                snake_.move(Direction::RIGHT);
                break;
            case 'q':
            case 'Q':
                game_over_ = true;
                std::cout << "Game quit by user.\n";
                return;
            default:
                // Invalid input, ignore
                break;
        }
        
        // Update game state
        game_over_ = !rules_.update_game_state(snake_, food_, map_);
        
        // Display updated game state
        display();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over! Final score: " << snake_.get_position().size() - 1 << "\n";
}

void Game::display() {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the map with snake and food
    std::vector<std::vector<char>> display_map(map_.get_height(), std::vector<char>(map_.get_width(), ' '));
    
    // Draw food
    Position food_pos = food_.get_position();
    display_map[food_pos.second][food_pos.first] = 'F';
    
    // Draw snake
    const auto& snake_positions = snake_.get_position();
    for (size_t i = 0; i < snake_positions.size(); ++i) {
        Position pos = snake_positions[i];
        if (i == 0) {
            // Head
            display_map[pos.second][pos.first] = 'H';
        } else {
            // Body
            display_map[pos.second][pos.first] = 'o';
        }
    }
    
    // Print the map
    for (int y = 0; y < map_.get_height(); ++y) {
        for (int x = 0; x < map_.get_width(); ++x) {
            std::cout << display_map[y][x] << ' ';
        }
        std::cout << '\n';
    }
    
    std::cout << "\nScore: " << snake_.get_position().size() - 1 << "\n";
}
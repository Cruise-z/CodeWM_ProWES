#include "Game.h"
#include <iostream>

Game::Game() : snake_(map_), food_(), rules_() {}

Game::~Game() = default;

void Game::run() {
    // Initialize game state
    food_.Generate(map_);
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.Draw();
        snake_.Draw(); // Assuming Snake has a Draw method
        food_.Draw();  // Assuming Food has a Draw method
        
        // Process user input (simplified)
        char input;
        std::cin.get(input);
        
        // Update game state based on input
        switch (input) {
            case 'w': snake_.Move(Direction::UP); break;
            case 's': snake_.Move(Direction::DOWN); break;
            case 'a': snake_.Move(Direction::LEFT); break;
            case 'd': snake_.Move(Direction::RIGHT); break;
            case 'q': return; // Quit game
        }
        
        // Apply game rules
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate(map_);
        }
        
        // Small delay to control game speed
        usleep(200000); // 0.2 seconds
    }
}
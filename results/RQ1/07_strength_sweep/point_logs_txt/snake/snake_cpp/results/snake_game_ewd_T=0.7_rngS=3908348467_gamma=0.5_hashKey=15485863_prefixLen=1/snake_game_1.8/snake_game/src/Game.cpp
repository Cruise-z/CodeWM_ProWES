#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false),
      score_(0) {
    // Initialize the game by generating initial food
    food_.generate(map_.getWidth(), map_.getHeight());
}

void Game::run() {
    while (!isGameOver()) {
        draw();
        updateGameState();
        
        // Small delay to control game speed (can be removed for headless mode)
        #ifdef _WIN32
            Sleep(100); // Windows sleep
        #else
            usleep(100000); // Unix/Linux sleep (100ms)
        #endif
    }
    
    // Game over screen
    draw();
    std::cout << "Game Over! Final Score: " << score_ << std::endl;
}

void Game::updateGameState() {
    // Move the snake
    snake_.move(Direction::RIGHT); // Default direction, in a real game this would be controlled by input
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
        game_over_ = true;
        return;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        score_++;
        food_.generate(map_.getWidth(), map_.getHeight());
    }
}

void Game::draw() {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls"); // Windows clear
    #else
        system("clear"); // Unix/Linux clear
    #endif
    
    // Draw the map
    map_.draw();
    
    // Draw the snake (simplified representation)
    Position head = snake_.getHeadPosition();
    std::cout << "Snake Head: (" << head.x << ", " << head.y << ")" << std::endl;
    
    // Draw the food
    Position foodPos = food_.getPosition();
    std::cout << "Food: (" << foodPos.x << ", " << foodPos.y << ")" << std::endl;
    
    // Draw score
    std::cout << "Score: " << score_ << std::endl;
}

bool Game::isGameOver() const {
    return game_over_;
}
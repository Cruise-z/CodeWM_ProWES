#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : player1_(new Player()), player2_(new Player()), rules_(new Rules()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete player1_;
    delete player2_;
    delete rules_;
}

/**
 * @brief Start the game execution
 * 
 * This method initiates the game flow by creating players and rules,
 * then proceeds through the game lifecycle.
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    
    // In a more complex implementation, this would handle game loop
    // For now, just demonstrate the orchestration
    player1_->place_mark(0);
    player2_->place_mark(1);
    
    std::cout << "Players have made their moves." << std::endl;
}

/**
 * @brief End the game execution
 * 
 * This method cleans up resources and finalizes the game state.
 */
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    
    // Check win condition
    if (rules_->check_win()) {
        std::cout << "We have a winner!" << std::endl;
    } else {
        std::cout << "Game ended without a winner." << std::endl;
    }
}
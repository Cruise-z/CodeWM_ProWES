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
 * Initializes the game and begins the gameplay loop
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a full implementation, this would contain the main game loop
    // For now, we just demonstrate the basic orchestration
    player1_->place_mark(0);
    player2_->place_mark(1);
    bool win = rules_->check_win();
    std::cout << "Win condition checked: " << (win ? "Win" : "No Win") << std::endl;
}

/**
 * @brief End the game execution
 * 
 * Cleans up resources and ends the game
 */
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
}
#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() : player1_(new Player()), player2_(new Player()), rules_(new Rules()) {}

Game::~Game() {
    delete player1_;
    delete player2_;
    delete rules_;
}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a real implementation, this would start the game loop
    // For now, we just initialize the game state
    rules_->get_board_state(); // Ensure board is initialized
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // Clean up any resources if needed
}
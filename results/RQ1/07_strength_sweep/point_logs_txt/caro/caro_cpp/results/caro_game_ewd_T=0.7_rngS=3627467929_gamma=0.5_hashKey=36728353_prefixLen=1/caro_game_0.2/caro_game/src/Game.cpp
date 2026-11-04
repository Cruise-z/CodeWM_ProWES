#include "Game.h"
#include <iostream>

Game::Game() : player1_(), player2_(), rules_(), game_active_(false) {}

Game::~Game() = default;

void Game::start_game() {
    game_active_ = true;
    std::cout << "Game started!" << std::endl;
    
    // Example of using player and rules
    // In a real implementation, this would involve actual gameplay logic
    player1_.place_mark(0);
    player2_.place_mark(1);
    
    // Check for win condition
    if (rules_.check_win()) {
        std::cout << "We have a winner!" << std::endl;
    }
}

void Game::end_game() {
    game_active_ = false;
    std::cout << "Game ended." << std::endl;
}
#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // Initialize game state here if needed
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // Clean up game state here if needed
}
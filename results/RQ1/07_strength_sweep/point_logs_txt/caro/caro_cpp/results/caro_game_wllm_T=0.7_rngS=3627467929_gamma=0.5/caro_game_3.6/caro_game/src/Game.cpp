#include "Game.h"
#include <iostream>

Game::Game() : is_game_over(false) {
    // Constructor initializes the game state
}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this might initialize the board,
    // set up players, etc.
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    is_game_over = true;
}
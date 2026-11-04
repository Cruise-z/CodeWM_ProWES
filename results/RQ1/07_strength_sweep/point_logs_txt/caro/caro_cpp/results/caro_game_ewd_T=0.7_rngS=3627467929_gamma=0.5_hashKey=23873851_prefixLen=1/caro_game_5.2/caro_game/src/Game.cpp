#include "Game.h"
#include <iostream>

Game::Game() : board{0} {
    // Constructor initializes an empty board
}

Game::~Game() {
    // Destructor
}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Game initialization logic would go here
    // For now, just print a message
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
    // Game cleanup logic would go here
    // For now, just print a message
}
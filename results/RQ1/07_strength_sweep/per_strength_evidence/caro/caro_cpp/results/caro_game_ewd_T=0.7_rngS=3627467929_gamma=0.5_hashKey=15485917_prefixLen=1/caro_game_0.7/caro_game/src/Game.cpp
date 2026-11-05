#include "Game.h"
#include <iostream>

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this might initialize the board
    // and set up game state
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complete implementation, this might display results
    // and clean up game state
}
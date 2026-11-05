#include "Game.h"
#include <iostream>

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this might initialize the game board,
    // set up players, etc.
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complete implementation, this might clean up resources,
    // display final scores, etc.
}
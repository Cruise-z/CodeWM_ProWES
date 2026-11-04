#include "Game.h"
#include <iostream>

Game::Game() : player1_(std::make_unique<Player>()), 
               player2_(std::make_unique<Player>()), 
               rules_(std::make_unique<Rules>()) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a real implementation, this might involve initializing the board,
    // setting up players, etc.
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a real implementation, this might involve cleaning up resources,
    // displaying final scores, etc.
}
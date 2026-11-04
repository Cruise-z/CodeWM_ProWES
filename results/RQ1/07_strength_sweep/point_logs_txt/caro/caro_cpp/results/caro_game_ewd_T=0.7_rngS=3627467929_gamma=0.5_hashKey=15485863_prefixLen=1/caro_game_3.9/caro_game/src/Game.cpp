#include "Game.h"
#include <iostream>

Game::Game() : player1_(std::make_unique<Player>()), 
               player2_(std::make_unique<Player>()), 
               rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complex implementation, this might involve:
    // - Initializing the board
    // - Setting up player turns
    // - Starting the game loop
    // For now, we just print a message
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complex implementation, this might involve:
    // - Displaying final scores
    // - Cleaning up resources
    // - Determining overall winner
    // For now, we just print a message
}
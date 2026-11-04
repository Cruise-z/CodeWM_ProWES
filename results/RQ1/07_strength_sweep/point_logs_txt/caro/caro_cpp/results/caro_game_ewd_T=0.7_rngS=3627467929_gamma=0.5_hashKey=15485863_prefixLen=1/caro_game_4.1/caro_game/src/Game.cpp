#include "Game.h"
#include <iostream>

Game::Game() : player1_(std::make_unique<Player>(1)), 
               player2_(std::make_unique<Player>(2)),
               rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this would contain game loop logic
    // For now, we just show a message
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this would handle cleanup and display results
    // For now, we just show a message
}
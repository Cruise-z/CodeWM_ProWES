#include "Game.h"
#include <iostream>

Game::Game() : player1_(std::make_unique<Player>()), 
               player2_(std::make_unique<Player>()),
               rules_(std::make_unique<Rules>()) {}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complete implementation, this would contain game initialization logic
    // such as resetting the board, setting up players, etc.
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complete implementation, this would contain cleanup logic
    // such as displaying results, saving scores, etc.
}
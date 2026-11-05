#include "Game.h"
#include <iostream>

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complete implementation, this would handle game initialization
    // such as resetting the board, setting up players, etc.
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complete implementation, this would handle game cleanup
    // such as displaying results, saving scores, etc.
}
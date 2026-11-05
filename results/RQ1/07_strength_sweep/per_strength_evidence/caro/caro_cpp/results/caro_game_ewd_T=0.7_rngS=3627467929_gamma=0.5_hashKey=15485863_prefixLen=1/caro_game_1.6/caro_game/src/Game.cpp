#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    // In a real implementation, this would contain game initialization logic
    // such as setting up the board, determining turn order, etc.
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game..." << std::endl;
    // In a real implementation, this would contain cleanup logic
    // such as displaying final scores, saving game state, etc.
}
#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() 
    : player1(std::make_unique<Player>()), 
      player2(std::make_unique<Player>()),
      rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this might initialize the game state
    // and begin the game loop
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complete implementation, this might clean up resources
    // and display final results
}
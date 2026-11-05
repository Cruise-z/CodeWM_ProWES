#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

void Game::start_game() {
    // Initialize players and rules
    player1_ = new Player();
    player2_ = new Player();
    rules_ = new Rules();
    
    std::cout << "Game started successfully." << std::endl;
}

void Game::end_game() {
    // Clean up dynamically allocated objects
    delete player1_;
    delete player2_;
    delete rules_;
    
    std::cout << "Game ended successfully." << std::endl;
}
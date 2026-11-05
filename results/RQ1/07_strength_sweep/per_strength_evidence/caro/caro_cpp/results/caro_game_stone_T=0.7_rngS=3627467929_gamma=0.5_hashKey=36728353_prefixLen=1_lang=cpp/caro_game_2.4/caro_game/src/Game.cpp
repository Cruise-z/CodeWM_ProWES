#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

void Game::start_game() {
    // Initialize players and rules
    player1_ = new Player();
    player2_ = new Player();
    rules_ = new Rules();
    
    // Print game start message
    std::cout << "Tic-Tac-Toe game started!" << std::endl;
    
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic setup
    std::cout << "Players and rules initialized." << std::endl;
}

void Game::end_game() {
    // Clean up dynamically allocated memory
    delete player1_;
    delete player2_;
    delete rules_;
    
    // Print game end message
    std::cout << "Tic-Tac-Toe game ended." << std::endl;
}
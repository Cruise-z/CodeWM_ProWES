#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <memory>

Game::Game() 
    : player1_(std::make_unique<Player>()) 
    , player2_(std::make_unique<Player>())
    , rules_(std::make_unique<Rules>()) {
}

void Game::start_game() {
    // Game initialization logic would go here
    // For now, we'll just indicate the game has started
}

void Game::end_game() {
    // Game cleanup logic would go here
    // For now, we'll just indicate the game has ended
}
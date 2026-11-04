#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

Game::~Game() {}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
}

void Game::play_turn(int position, int player_id) {
    // Validate move
    if (rules.is_valid_move(board, position)) {
        // Place mark on board
        board[position] = player_id;
        
        // Check for win
        if (rules.check_win(board, player_id)) {
            std::cout << "Player " << player_id << " wins!" << std::endl;
        }
        // Check for draw
        else if (rules.is_board_full(board)) {
            std::cout << "Game ended in a draw!" << std::endl;
        }
    } else {
        std::cout << "Invalid move!" << std::endl;
    }
}

bool Game::is_game_over() {
    return rules.check_win(board, 1) || rules.check_win(board, 2) || rules.is_board_full(board);
}
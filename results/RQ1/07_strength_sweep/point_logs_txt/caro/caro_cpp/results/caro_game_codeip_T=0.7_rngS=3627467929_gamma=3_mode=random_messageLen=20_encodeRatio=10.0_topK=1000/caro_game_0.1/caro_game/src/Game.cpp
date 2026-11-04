#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
}

void Game::play_turn(int position, int player_id) {
    // Convert position (0-8) to row and column indices
    int row = position / 3;
    int col = position % 3;
    
    // Place the mark if the position is valid and empty
    if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == 0) {
        board[row][col] = player_id;
    }
}

bool Game::is_game_over() const {
    // Check for win or draw
    return rules.check_win(board, 1) || rules.check_win(board, 2) || 
           !rules.check_win(board, 1) && !rules.check_win(board, 2) && 
           std::any_of(board.begin(), board.end(), 
                      [](const std::vector<int>& row) {
                          return std::find(row.begin(), row.end(), 0) != row.end();
                      });
}

int Game::get_winner() const {
    if (rules.check_win(board, 1)) {
        return 1;
    } else if (rules.check_win(board, 2)) {
        return 2;
    }
    return 0; // No winner
}
#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game...\n";
    
    // Game loop
    while (!is_game_over()) {
        // Display current board state
        std::cout << "Current board:\n";
        for (int i = 0; i < 9; i++) {
            if (board[i] == 0) {
                std::cout << "- ";
            } else if (board[i] == 1) {
                std::cout << "X ";
            } else {
                std::cout << "O ";
            }
            
            if ((i + 1) % 3 == 0) {
                std::cout << "\n";
            }
        }
        std::cout << "\n";
        
        // Get player 1's move
        std::cout << "Player 1's turn (X). Enter position (0-8): ";
        int pos1;
        std::cin >> pos1;
        
        if (pos1 >= 0 && pos1 < 9 && board[pos1] == 0) {
            play_turn(pos1, 1);
        } else {
            std::cout << "Invalid move! Try again.\n";
            continue;
        }
        
        if (is_game_over()) break;
        
        // Get player 2's move
        std::cout << "Player 2's turn (O). Enter position (0-8): ";
        int pos2;
        std::cin >> pos2;
        
        if (pos2 >= 0 && pos2 < 9 && board[pos2] == 0) {
            play_turn(pos2, 2);
        } else {
            std::cout << "Invalid move! Try again.\n";
            continue;
        }
    }
    
    // Display final board state
    std::cout << "Final board:\n";
    for (int i = 0; i < 9; i++) {
        if (board[i] == 0) {
            std::cout << "- ";
        } else if (board[i] == 1) {
            std::cout << "X ";
        } else {
            std::cout << "O ";
        }
        
        if ((i + 1) % 3 == 0) {
            std::cout << "\n";
        }
    }
    std::cout << "\n";
    
    // Announce result
    if (rules.check_win(board, 1)) {
        std::cout << "Player 1 (X) wins!\n";
    } else if (rules.check_win(board, 2)) {
        std::cout << "Player 2 (O) wins!\n";
    } else {
        std::cout << "It's a draw!\n";
    }
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game...\n";
}

void Game::play_turn(int position, int player_id) {
    if (player_id == 1) {
        player1.place_mark(position, board);
    } else {
        player2.place_mark(position, board);
    }
}

bool Game::is_game_over() const {
    return rules.check_win(board, 1) || rules.check_win(board, 2) || rules.is_draw(board);
}
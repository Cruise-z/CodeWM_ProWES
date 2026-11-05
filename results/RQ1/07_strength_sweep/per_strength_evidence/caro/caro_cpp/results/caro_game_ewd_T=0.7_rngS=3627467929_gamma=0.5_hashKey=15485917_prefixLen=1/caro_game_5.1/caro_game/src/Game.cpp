/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Game.h"
#include <iostream>
#include <vector>

/**
 * @brief Constructs a new Game object.
 * 
 * Initializes the game with two players and a rules engine.
 */
Game::Game() {}

/**
 * @brief Starts the game execution.
 * 
 * This method orchestrates the game loop, allowing players to take turns
 * and checking for win conditions after each move.
 */
void Game::start_game() {
    // Initialize an empty board
    std::vector<int> board(kBoardSize, kEmptyCell);
    
    // Game loop
    bool game_over = false;
    int current_player = kPlayer1Mark;  // Player 1 starts
    
    while (!game_over) {
        // Display the current board state
        std::cout << "Current board:" << std::endl;
        for (int i = 0; i < kBoardSize; ++i) {
            if (board[i] == kEmptyCell) {
                std::cout << " ";
            } else if (board[i] == kPlayer1Mark) {
                std::cout << "X";
            } else {
                std::cout << "O";
            }
            
            // Add separators between cells
            if ((i + 1) % 3 != 0) {
                std::cout << "|";
            } else if (i != kBoardSize - 1) {
                std::cout << std::endl << "-+-+-" << std::endl;
            }
        }
        std::cout << std::endl;
        
        // Get player's move
        int position;
        std::cout << "Player " << (current_player == kPlayer1Mark ? "X" : "O") 
                  << ", enter position (0-8): ";
        std::cin >> position;
        
        // Validate and apply the move
        if (position >= 0 && position < kBoardSize && board[position] == kEmptyCell) {
            // Place the mark
            if (current_player == kPlayer1Mark) {
                player1_.place_mark(board, position);
            } else {
                player2_.place_mark(board, position);
            }
            
            // Check for win
            if (rules_.check_win(board, current_player)) {
                std::cout << "Player " << (current_player == kPlayer1Mark ? "X" : "O") 
                          << " wins!" << std::endl;
                game_over = true;
            } else {
                // Check for draw
                bool is_draw = true;
                for (int i = 0; i < kBoardSize; ++i) {
                    if (board[i] == kEmptyCell) {
                        is_draw = false;
                        break;
                    }
                }
                
                if (is_draw) {
                    std::cout << "It's a draw!" << std::endl;
                    game_over = true;
                } else {
                    // Switch players
                    current_player = (current_player == kPlayer1Mark) ? kPlayer2Mark : kPlayer1Mark;
                }
            }
        } else {
            std::cout << "Invalid move! Try again." << std::endl;
        }
    }
}

/**
 * @brief Ends the game.
 * 
 * Cleans up any resources and finalizes the game state.
 */
void Game::end_game() {
    // In a more complex implementation, this could clean up resources
    // For now, we just print a message
    std::cout << "Game ended." << std::endl;
}
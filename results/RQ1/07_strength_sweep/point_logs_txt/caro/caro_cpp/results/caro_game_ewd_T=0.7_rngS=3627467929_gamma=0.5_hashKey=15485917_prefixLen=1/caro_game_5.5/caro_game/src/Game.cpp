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

/**
 * @brief Constructs a new Game object.
 * 
 * Initializes two players and a rules engine for the game.
 */
Game::Game()
    : player1_(std::make_unique<Player>(1)),
      player2_(std::make_unique<Player>(2)),
      rules_(std::make_unique<Rules>()) {}

/**
 * @brief Starts the game execution.
 * 
 * This method orchestrates the game loop, including player turns and win condition checks.
 * It continues until a win condition is met or the board is full.
 */
void Game::start_game() {
    // Initialize an empty board
    std::vector<int> board(9, 0);  // 9 positions, all initialized to 0 (empty)
    
    bool game_over = false;
    int current_player_id = 1;  // Player 1 starts
    
    while (!game_over) {
        // Display the current board state
        std::cout << "Current board:" << std::endl;
        for (int i = 0; i < 9; i++) {
            if (board[i] == 0) {
                std::cout << " ";
            } else if (board[i] == 1) {
                std::cout << "X";
            } else {
                std::cout << "O";
            }
            if (i == 2 || i == 5) {
                std::cout << "\n---------\n";
            } else if (i != 8) {
                std::cout << " | ";
            }
        }
        std::cout << "\n\n";
        
        // Get player input
        int position;
        std::cout << "Player " << current_player_id << ", enter position (0-8): ";
        std::cin >> position;
        
        // Validate and place the mark
        if (position >= 0 && position <= 8 && board[position] == 0) {
            // Place the mark
            if (current_player_id == 1) {
                board[position] = 1;
            } else {
                board[position] = 2;
            }
            
            // Check for win condition
            if (rules_->check_win(board, current_player_id)) {
                std::cout << "Player " << current_player_id << " wins!" << std::endl;
                game_over = true;
            } else {
                // Check for draw
                bool is_draw = true;
                for (int i = 0; i < 9; i++) {
                    if (board[i] == 0) {
                        is_draw = false;
                        break;
                    }
                }
                
                if (is_draw) {
                    std::cout << "It's a draw!" << std::endl;
                    game_over = true;
                } else {
                    // Switch to the other player
                    current_player_id = (current_player_id == 1) ? 2 : 1;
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
 * Cleans up any resources and prepares the game for termination.
 */
void Game::end_game() {
    // In a more complex implementation, this might clean up resources or save state
    // For this simple version, we just print a message
    std::cout << "Game ended." << std::endl;
}
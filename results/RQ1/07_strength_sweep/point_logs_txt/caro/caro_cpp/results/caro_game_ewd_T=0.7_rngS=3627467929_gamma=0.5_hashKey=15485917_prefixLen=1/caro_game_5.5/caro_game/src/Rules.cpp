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

#include "Rules.h"

/**
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if a player has won the game.
 * 
 * Evaluates the current board state to determine if the specified player has won
 * by getting three of their marks in a row, column, or diagonal.
 * 
 * @param board The current state of the game board (size 9, values 0=empty, 1=player1, 2=player2)
 * @param player_id The ID of the player to check for a win (1 or 2)
 * @return true if the specified player has won, false otherwise
 */
bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Check rows
    if (is_line_winner(board, player_id, 0, 1, 2)) return true;
    if (is_line_winner(board, player_id, 3, 4, 5)) return true;
    if (is_line_winner(board, player_id, 6, 7, 8)) return true;
    
    // Check columns
    if (is_line_winner(board, player_id, 0, 3, 6)) return true;
    if (is_line_winner(board, player_id, 1, 4, 7)) return true;
    if (is_line_winner(board, player_id, 2, 5, 8)) return true;
    
    // Check diagonals
    if (is_line_winner(board, player_id, 0, 4, 8)) return true;
    if (is_line_winner(board, player_id, 2, 4, 6)) return true;
    
    return false;
}

/**
 * @brief Helper method to check if a specific line (row, column, or diagonal) is a win for the player
 * 
 * @param board The current state of the game board
 * @param player_id The ID of the player to check for a win (1 or 2)
 * @param a First index of the line
 * @param b Second index of the line
 * @param c Third index of the line
 * @return true if all three positions in the line belong to the player, false otherwise
 */
bool Rules::is_line_winner(const std::vector<int>& board, int player_id, int a, int b, int c) const {
    return (board[a] == player_id && board[b] == player_id && board[c] == player_id);
}
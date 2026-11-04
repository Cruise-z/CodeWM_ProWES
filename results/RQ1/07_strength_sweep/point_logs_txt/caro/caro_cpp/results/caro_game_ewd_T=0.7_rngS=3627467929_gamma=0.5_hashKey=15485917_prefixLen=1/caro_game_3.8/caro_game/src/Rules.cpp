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
#include <stdexcept>

/**
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // Default constructor - no additional initialization needed
}

/**
 * @brief Checks if there is a winner on the board.
 * 
 * Evaluates the current board state to determine if any player has won.
 * A win occurs when a player has three of their marks in a row, column, or diagonal.
 * 
 * @param board The current state of the game board (size 9), where:
 *              0 represents an empty cell,
 *              1 represents a mark by player 1,
 *              2 represents a mark by player 2.
 * @return bool True if a player has won, false otherwise.
 */
bool Rules::check_win(const std::vector<int>& board) const {
    // Validate board size
    if (board.size() != kBoardSize) {
        throw std::invalid_argument("Board must have exactly 9 cells");
    }
    
    // Check for wins for both players
    for (int player : {kPlayer1, kPlayer2}) {
        if (check_row(board, 0, player) || 
            check_row(board, 1, player) || 
            check_row(board, 2, player) ||
            check_column(board, 0, player) || 
            check_column(board, 1, player) || 
            check_column(board, 2, player) ||
            check_diagonal(board, player)) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if a specific player has won in a given row.
 * 
 * @param board The current state of the game board.
 * @param row The row index to check (0-2).
 * @param player The player ID to check for (1 or 2).
 * @return bool True if the specified player has three marks in the row, false otherwise.
 */
bool Rules::check_row(const std::vector<int>& board, int row, int player) const {
    // Validate row index
    if (row < 0 || row > 2) {
        return false;
    }
    
    // Check if all three cells in the row belong to the player
    int start_index = row * 3;
    return (board[start_index] == player && 
            board[start_index + 1] == player && 
            board[start_index + 2] == player);
}

/**
 * @brief Checks if a specific player has won in a given column.
 * 
 * @param board The current state of the game board.
 * @param col The column index to check (0-2).
 * @param player The player ID to check for (1 or 2).
 * @return bool True if the specified player has three marks in the column, false otherwise.
 */
bool Rules::check_column(const std::vector<int>& board, int col, int player) const {
    // Validate column index
    if (col < 0 || col > 2) {
        return false;
    }
    
    // Check if all three cells in the column belong to the player
    return (board[col] == player && 
            board[col + 3] == player && 
            board[col + 6] == player);
}

/**
 * @brief Checks if a specific player has won in a diagonal.
 * 
 * @param board The current state of the game board.
 * @param player The player ID to check for (1 or 2).
 * @return bool True if the specified player has three marks in a diagonal, false otherwise.
 */
bool Rules::check_diagonal(const std::vector<int>& board, int player) const {
    // Check main diagonal (top-left to bottom-right)
    if (board[0] == player && board[4] == player && board[8] == player) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board[2] == player && board[4] == player && board[6] == player) {
        return true;
    }
    
    return false;
}
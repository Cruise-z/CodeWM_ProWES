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
#include <vector>

// Default constructor
Rules::Rules() = default;

// Destructor
Rules::~Rules() = default;

// Check if there is a winner on the board
// Parameters:
//   board: the current state of the game board
// Returns:
//   true if there is a winner, false otherwise
bool Rules::check_win(const std::vector<int>& board) const {
    // Check for horizontal wins
    if (check_horizontal_win(board, 1) || check_horizontal_win(board, 2)) {
        return true;
    }
    
    // Check for vertical wins
    if (check_vertical_win(board, 1) || check_vertical_win(board, 2)) {
        return true;
    }
    
    // Check for diagonal wins
    if (check_diagonal_win(board, 1) || check_diagonal_win(board, 2)) {
        return true;
    }
    
    return false;
}

// Helper method to check if a player has won horizontally
bool Rules::check_horizontal_win(const std::vector<int>& board, int player) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] == player && board[i+1] == player && board[i+2] == player) {
            return true;
        }
    }
    return false;
}

// Helper method to check if a player has won vertically
bool Rules::check_vertical_win(const std::vector<int>& board, int player) const {
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[i] == player && board[i+3] == player && board[i+6] == player) {
            return true;
        }
    }
    return false;
}

// Helper method to check if a player has won diagonally
bool Rules::check_diagonal_win(const std::vector<int>& board, int player) const {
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
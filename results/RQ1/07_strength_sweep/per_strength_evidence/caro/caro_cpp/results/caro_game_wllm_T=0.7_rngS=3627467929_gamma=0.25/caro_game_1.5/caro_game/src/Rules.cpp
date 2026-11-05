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

// Check if there is a winner on the board
// Returns true if there is a winning condition, false otherwise
bool Rules::check_win(const std::array<std::array<int, 3>, 3>& board) {
    // Check for horizontal wins
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check for vertical wins
    for (int j = 0; j < 3; ++j) {
        if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
            return true;
        }
    }
    
    // Check for diagonal wins
    if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }
    
    // No win condition found
    return false;
}

// Helper function to check if a player has won horizontally
bool Rules::check_horizontal_win(const std::array<std::array<int, 3>, 3>& board, int player) {
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
            return true;
        }
    }
    return false;
}

// Helper function to check if a player has won vertically
bool Rules::check_vertical_win(const std::array<std::array<int, 3>, 3>& board, int player) {
    for (int j = 0; j < 3; ++j) {
        if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
            return true;
        }
    }
    return false;
}

// Helper function to check if a player has won diagonally
bool Rules::check_diagonal_win(const std::array<std::array<int, 3>, 3>& board, int player) {
    // Check main diagonal
    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
        return true;
    }
    
    // Check anti-diagonal
    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
        return true;
    }
    
    return false;
}
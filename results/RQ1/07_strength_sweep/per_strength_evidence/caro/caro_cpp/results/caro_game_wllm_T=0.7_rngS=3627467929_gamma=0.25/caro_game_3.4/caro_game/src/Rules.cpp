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

// Default constructor
Rules::Rules() = default;

// Check if there is a winner on the board
// Returns true if there is a winning condition, false otherwise
bool Rules::check_win(const std::array<int, 9>& board) const {
    // Check all possible winning combinations
    // Rows
    if (is_winner(board[0], board) && board[0] != 0) return true;
    if (is_winner(board[3], board) && board[3] != 0) return true;
    if (is_winner(board[6], board) && board[6] != 0) return true;
    
    // Columns
    if (is_winner(board[0], board) && board[0] != 0) return true;
    if (is_winner(board[1], board) && board[1] != 0) return true;
    if (is_winner(board[2], board) && board[2] != 0) return true;
    
    // Diagonals
    if (is_winner(board[0], board) && board[0] != 0) return true;
    if (is_winner(board[4], board) && board[4] != 0) return true;
    
    return false;
}

// Helper function to check if a specific player has won
// Returns true if player with the given mark has won, false otherwise
bool Rules::is_winner(int player_mark, const std::array<int, 9>& board) const {
    // Check rows
    if (board[0] == player_mark && board[1] == player_mark && board[2] == player_mark) {
        return true;
    }
    if (board[3] == player_mark && board[4] == player_mark && board[5] == player_mark) {
        return true;
    }
    if (board[6] == player_mark && board[7] == player_mark && board[8] == player_mark) {
        return true;
    }
    
    // Check columns
    if (board[0] == player_mark && board[3] == player_mark && board[6] == player_mark) {
        return true;
    }
    if (board[1] == player_mark && board[4] == player_mark && board[7] == player_mark) {
        return true;
    }
    if (board[2] == player_mark && board[5] == player_mark && board[8] == player_mark) {
        return true;
    }
    
    // Check diagonals
    if (board[0] == player_mark && board[4] == player_mark && board[8] == player_mark) {
        return true;
    }
    if (board[2] == player_mark && board[4] == player_mark && board[6] == player_mark) {
        return true;
    }
    
    return false;
}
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

// Constructor
Rules::Rules() = default;

// Destructor
Rules::~Rules() = default;

/**
 * @brief Check if a player has won the game
 * @param board Array representing the current game board state (size 9)
 * @param player_id ID of the player to check for winning condition (1 or 2)
 * @return true if the specified player has won, false otherwise
 */
bool Rules::check_win(const int board[9], int player_id) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] == player_id && board[i+1] == player_id && board[i+2] == player_id) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[i] == player_id && board[i+3] == player_id && board[i+6] == player_id) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] == player_id && board[4] == player_id && board[8] == player_id) {
        return true;
    }
    
    if (board[2] == player_id && board[4] == player_id && board[6] == player_id) {
        return true;
    }
    
    return false;
}
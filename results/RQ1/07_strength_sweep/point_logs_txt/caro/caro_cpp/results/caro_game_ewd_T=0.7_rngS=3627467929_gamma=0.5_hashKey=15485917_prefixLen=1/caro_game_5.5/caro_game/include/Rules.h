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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include <vector>

/**
 * @brief Implements the rules of the Tic Tac Toe game.
 * 
 * This class contains all the logic for determining valid moves, checking win conditions,
 * and managing the game state according to standard Tic Tac Toe rules.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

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
    bool check_win(const std::vector<int>& board, int player_id) const;

 private:
    // Helper method to check if a specific line (row, column, or diagonal) is a win for the player
    bool is_line_winner(const std::vector<int>& board, int player_id, int a, int b, int c) const;
};

#endif  // INCLUDE_RULES_H_
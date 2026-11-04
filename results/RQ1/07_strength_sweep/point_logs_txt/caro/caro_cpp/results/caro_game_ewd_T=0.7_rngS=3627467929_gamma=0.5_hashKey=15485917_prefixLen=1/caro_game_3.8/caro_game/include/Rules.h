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
 * This class contains the logic for validating moves and detecting win conditions.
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
    bool check_win(const std::vector<int>& board) const;

 private:
    static constexpr int kBoardSize = 9;     /**< Size of the game board (3x3) */
    static constexpr int kPlayer1 = 1;       /**< Mark value representing player 1 */
    static constexpr int kPlayer2 = 2;       /**< Mark value representing player 2 */
    static constexpr int kEmptyCell = 0;     /**< Mark value representing an empty cell */
    
    /**
     * @brief Checks if a specific player has won in a given row.
     * 
     * @param board The current state of the game board.
     * @param row The row index to check (0-2).
     * @param player The player ID to check for (1 or 2).
     * @return bool True if the specified player has three marks in the row, false otherwise.
     */
    bool check_row(const std::vector<int>& board, int row, int player) const;
    
    /**
     * @brief Checks if a specific player has won in a given column.
     * 
     * @param board The current state of the game board.
     * @param col The column index to check (0-2).
     * @param player The player ID to check for (1 or 2).
     * @return bool True if the specified player has three marks in the column, false otherwise.
     */
    bool check_column(const std::vector<int>& board, int col, int player) const;
    
    /**
     * @brief Checks if a specific player has won in a diagonal.
     * 
     * @param board The current state of the game board.
     * @param player The player ID to check for (1 or 2).
     * @return bool True if the specified player has three marks in a diagonal, false otherwise.
     */
    bool check_diagonal(const std::vector<int>& board, int player) const;
};

#endif  // INCLUDE_RULES_H_
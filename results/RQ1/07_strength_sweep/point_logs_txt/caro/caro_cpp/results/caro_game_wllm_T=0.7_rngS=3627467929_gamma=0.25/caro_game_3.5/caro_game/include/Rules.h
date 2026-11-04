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

#include <array>
#include <vector>

class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;

    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;

    /**
     * Check if there is a winner on the board.
     * @param board The current board state represented as an array of 9 integers.
     *              Each element can be 0 (empty), 1 (player1), or 2 (player2).
     * @return true if there is a winner, false otherwise.
     */
    virtual bool check_win(const std::array<int, 9>& board) const;

    /**
     * Check if the game is a draw.
     * @param board The current board state represented as an array of 9 integers.
     *              Each element can be 0 (empty), 1 (player1), or 2 (player2).
     * @return true if the game is a draw, false otherwise.
     */
    virtual bool check_draw(const std::array<int, 9>& board) const;

    /**
     * Get all possible winning combinations.
     * @return A vector of vectors containing indices that form winning lines.
     */
    static std::vector<std::vector<int>> get_winning_combinations();

private:
    // Helper method to check if a specific line has a winner
    bool is_line_winner(const std::array<int, 9>& board, 
                        const std::vector<int>& line) const;
};

#endif // INCLUDE_RULES_H_
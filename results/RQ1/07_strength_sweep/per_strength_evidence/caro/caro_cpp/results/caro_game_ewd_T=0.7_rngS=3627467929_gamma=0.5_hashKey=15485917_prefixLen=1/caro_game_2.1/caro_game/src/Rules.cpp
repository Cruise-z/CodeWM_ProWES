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

Rules::Rules() {}

bool Rules::check_win(const std::vector<std::vector<int>>& board, int player_mark) const {
    // Check rows
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (board[i][0] == player_mark && board[i][1] == player_mark && board[i][2] == player_mark) {
            return true;
        }
    }

    // Check columns
    for (int j = 0; j < BOARD_SIZE; ++j) {
        if (board[0][j] == player_mark && board[1][j] == player_mark && board[2][j] == player_mark) {
            return true;
        }
    }

    // Check main diagonal
    if (board[0][0] == player_mark && board[1][1] == player_mark && board[2][2] == player_mark) {
        return true;
    }

    // Check anti-diagonal
    if (board[0][2] == player_mark && board[1][1] == player_mark && board[2][0] == player_mark) {
        return true;
    }

    return false;
}
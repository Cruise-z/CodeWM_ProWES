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

// Forward declarations to avoid circular dependency
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if the game has been won
  // Returns:
  //   true if there is a winner, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw
  // Returns:
  //   true if the game is a draw, false otherwise
  bool check_draw() const;
  
  // Check if a move is valid
  // Parameters:
  //   position: integer representing the position on the board (0-8)
  // Returns:
  //   true if the move is valid, false otherwise
  bool is_valid_move(int position) const;
  
  // Get the current board state
  // Returns:
  //   array representing the board state
  // Note: This is a simplified representation for the purpose of this exercise
  // In a real implementation, this would likely be more complex
  int get_board_state() const;
  
  // Set the board state for testing purposes
  // Parameters:
  //   board_state: integer representing the board state
  void set_board_state(int board_state);
  
  // Reset the board state
  void reset_board();
  
  // Get the current player
  // Returns:
  //   integer representing the current player (1 or 2)
  int get_current_player() const;
  
  // Set the current player
  // Parameters:
  //   player: integer representing the player (1 or 2)
  void set_current_player(int player);
  
  // Make a move on the board
  // Parameters:
  //   position: integer representing the position on the board (0-8)
  //   player: integer representing the player making the move (1 or 2)
  // Returns:
  //   true if the move was successful, false otherwise
  bool make_move(int position, int player);
  
  // Check if a specific position is occupied
  // Parameters:
  //   position: integer representing the position on the board (0-8)
  // Returns:
  //   true if the position is occupied, false otherwise
  bool is_position_occupied(int position) const;

 private:
  // Internal representation of the board state
  // For simplicity, we're using a single integer to represent the board state
  // In a real implementation, this would be an array or similar structure
  int board_state_;
  
  // Current player (1 or 2)
  int current_player_;
};

#endif  // INCLUDE_RULES_H_
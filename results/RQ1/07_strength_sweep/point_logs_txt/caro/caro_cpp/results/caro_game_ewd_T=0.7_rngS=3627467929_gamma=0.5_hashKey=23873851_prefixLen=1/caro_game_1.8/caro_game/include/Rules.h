#ifndef RULES_H
#define RULES_H

#include <array>

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if the current board state results in a win
    // Parameters:
    //   board: array representing the 3x3 board (9 elements)
    //          Each element is either 0 (empty), 1 (player1), or 2 (player2)
    // Returns:
    //   true if there's a winning condition, false otherwise
    bool check_win(const std::array<int, 9>& board) const;
    
    // Check if the game is a draw (board full with no winner)
    // Parameters:
    //   board: array representing the 3x3 board (9 elements)
    // Returns:
    //   true if the game is a draw, false otherwise
    bool check_draw(const std::array<int, 9>& board) const;
    
    // Get the winning player (1 or 2) if there's a winner, 0 otherwise
    // Parameters:
    //   board: array representing the 3x3 board (9 elements)
    // Returns:
    //   1 if player1 wins, 2 if player2 wins, 0 otherwise
    int get_winner(const std::array<int, 9>& board) const;

private:
    // Helper method to check if a specific player has won
    // Parameters:
    //   board: array representing the 3x3 board (9 elements)
    //   player_id: id of the player to check (1 or 2)
    // Returns:
    //   true if the specified player has won, false otherwise
    bool check_player_win(const std::array<int, 9>& board, int player_id) const;
    
    // Define winning combinations (rows, columns, diagonals)
    static const std::array<std::array<int, 3>, 8> WINNING_COMBINATIONS;
};

#endif // RULES_H
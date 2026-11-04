#ifndef RULES_H
#define RULES_H

#include <vector>
#include <array>

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if the specified player has won the game
    // Returns true if the player has won, false otherwise
    bool check_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
    
    // Check if the game is a draw (board is full and no winner)
    // Returns true if the game is a draw, false otherwise
    bool is_draw(const std::array<std::array<int, 3>, 3>& board) const;

private:
    // Helper function to check if a player has three marks in a row
    bool check_row(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
    
    // Helper function to check if a player has three marks in a column
    bool check_column(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
    
    // Helper function to check if a player has three marks in a diagonal
    bool check_diagonal(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
};

#endif // RULES_H
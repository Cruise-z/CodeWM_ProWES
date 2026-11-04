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
    // Helper function to check if a player has won horizontally
    bool check_horizontal_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
    
    // Helper function to check if a player has won vertically
    bool check_vertical_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
    
    // Helper function to check if a player has won diagonally
    bool check_diagonal_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const;
};

#endif // RULES_H
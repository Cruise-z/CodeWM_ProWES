#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winning condition on the board
    // Returns true if a player has won, false otherwise
    bool check_win() const;

private:
    // Internal representation of the game board
    // Using a simple array to represent a 3x3 board
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    int board_[3][3];
    
    // Helper function to check rows for a win
    bool check_rows() const;
    
    // Helper function to check columns for a win
    bool check_columns() const;
    
    // Helper function to check diagonals for a win
    bool check_diagonals() const;
};

#endif // RULES_H
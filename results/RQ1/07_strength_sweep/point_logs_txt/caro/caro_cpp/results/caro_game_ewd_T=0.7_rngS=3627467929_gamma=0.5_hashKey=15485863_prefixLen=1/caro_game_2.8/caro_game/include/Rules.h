#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid unnecessary includes
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a win condition
    // Returns:
    //   true if there is a win, false otherwise
    bool check_win() const;

private:
    // Internal board state representation
    // Using a simple array to represent a 3x3 board
    // 0 represents empty cell, 1 represents player1's mark, 2 represents player2's mark
    int board_[9];
    
    // Helper function to check win conditions for a specific player
    bool check_win_for_player(int player_id) const;
};

#endif // RULES_H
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
    
    // Check if there is a win condition on the board
    // Returns true if a player has won, false otherwise
    bool check_win() const;

private:
    // Internal board state representation
    // Using a simple array for demonstration purposes
    // In a real implementation, this would be more sophisticated
    static const int BOARD_SIZE = 9;
    char board_[BOARD_SIZE];
    
    // Helper function to check winning combinations
    bool check_winner(char player_id) const;
    
    // Helper function to initialize the board
    void initialize_board();
};

#endif // RULES_H
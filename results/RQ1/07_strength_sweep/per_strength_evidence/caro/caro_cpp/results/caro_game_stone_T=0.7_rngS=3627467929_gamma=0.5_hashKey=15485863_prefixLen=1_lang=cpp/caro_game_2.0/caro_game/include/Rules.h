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
    
    // Check if there is a winner
    bool check_win() const;

private:
    // Board state representation
    static const int BOARD_SIZE = 9;
    bool board_state[BOARD_SIZE];
    
    // Helper method to check rows
    bool check_rows() const;
    
    // Helper method to check columns
    bool check_columns() const;
    
    // Helper method to check diagonals
    bool check_diagonals() const;
};

#endif // RULES_H
#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H
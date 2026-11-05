#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;
    
    // Check if there is a winner in the current game state
    virtual bool check_win() const = 0;
};

#endif // TICTACTOE_RULES_H
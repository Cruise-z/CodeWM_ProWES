#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;
    
    // Check if there is a winner
    virtual bool check_win() = 0;
};

#endif // RULES_H
#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_win() const;
};

#endif // RULES_H
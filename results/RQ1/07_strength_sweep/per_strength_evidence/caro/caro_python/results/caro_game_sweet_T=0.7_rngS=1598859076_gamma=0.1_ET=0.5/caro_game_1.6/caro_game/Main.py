"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game prints a single status line and exits.
    
    Returns:
        The final CaroGame instance after executing all moves.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # Positions: (0,0) through (0,8) form a horizontal line
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as a single line
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()
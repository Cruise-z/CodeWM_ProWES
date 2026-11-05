"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game prints a single status line and exits.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Positions chosen to create a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win here
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()
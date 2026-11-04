"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game prints its final status and exits.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Positions chosen to create a horizontal line of 5 X's
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10), # O eighth
        (7, 2),  # X ninth - creates 5-in-a-row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status as required
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()
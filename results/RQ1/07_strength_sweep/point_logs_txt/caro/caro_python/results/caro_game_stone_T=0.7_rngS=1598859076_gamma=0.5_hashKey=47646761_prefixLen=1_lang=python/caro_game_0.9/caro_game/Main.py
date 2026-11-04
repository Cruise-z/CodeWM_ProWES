"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game prints a single status line and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 6),  # X first
        (7, 5),  # O second
        (7, 7),  # X third
        (7, 4),  # O fourth
        (7, 8),  # X fifth
        (7, 3),  # O sixth
        (7, 9),  # X seventh
        (7, 2),  # O eighth
        (7, 10), # X ninth - creates 5-in-a-row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()
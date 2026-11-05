"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence produces a horizontal win for Player X on the ninth move.
    Prints a single status line and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Moves are: (row, col) positions for a horizontal win
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins horizontally
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()
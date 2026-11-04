"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are: (row, col) positions for X to win horizontally
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - should win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()
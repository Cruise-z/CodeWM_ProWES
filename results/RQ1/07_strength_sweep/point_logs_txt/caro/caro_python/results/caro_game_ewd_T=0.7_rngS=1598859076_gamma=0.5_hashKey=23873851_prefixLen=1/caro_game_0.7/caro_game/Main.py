"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are designed to create a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
        (8, 7),  # O fourth
        (7, 8),  # X fifth
        (8, 8),  # O sixth
        (7, 9),  # X seventh
        (8, 9),  # O eighth
        (7, 10), # X ninth - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
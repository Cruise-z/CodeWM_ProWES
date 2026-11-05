"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are: (row, col) pairs for X to win horizontally
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 5),  # X third
        (7, 6),  # O fourth
        (7, 7),  # X fifth
        (7, 8),  # O sixth
        (7, 9),  # X seventh
        (7, 10), # O eighth
        (7, 11), # X ninth - wins
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")
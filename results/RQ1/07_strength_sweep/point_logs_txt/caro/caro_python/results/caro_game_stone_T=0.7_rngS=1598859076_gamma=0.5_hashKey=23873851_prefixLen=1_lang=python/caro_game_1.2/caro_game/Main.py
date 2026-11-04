"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are chosen to create a horizontal line of 5 X's starting at (7, 2)
    moves = [
        (7, 2),  # X first
        (7, 0),  # O second
        (7, 3),  # X third
        (7, 1),  # O fourth
        (7, 4),  # X fifth
        (6, 2),  # O sixth
        (7, 5),  # X seventh
        (8, 2),  # O eighth
        (7, 6),  # X ninth - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
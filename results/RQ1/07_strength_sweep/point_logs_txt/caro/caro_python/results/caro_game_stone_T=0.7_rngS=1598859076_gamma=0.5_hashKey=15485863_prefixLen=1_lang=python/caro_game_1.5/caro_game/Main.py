"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for each move
    moves = [
        (7, 5),  # X places at center-left
        (8, 5),  # O places below X
        (7, 6),  # X places to the right of first X
        (8, 6),  # O places below second X
        (7, 7),  # X places to the right of second X
        (8, 7),  # O places below third X
        (7, 8),  # X places to the right of third X
        (8, 8),  # O places below fourth X
        (7, 9),  # X places to the right of fourth X - completes 5-in-a-row!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")
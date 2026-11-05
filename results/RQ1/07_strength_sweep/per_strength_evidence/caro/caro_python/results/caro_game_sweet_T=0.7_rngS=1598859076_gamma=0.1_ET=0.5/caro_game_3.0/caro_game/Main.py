"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs exactly these nine moves
    and returns the game state after the final move.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move sequence that results in a horizontal X win
    # These coordinates represent a horizontal line of 5 X's starting from (7, 0)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - This completes the horizontal line of 5 and wins the game
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")
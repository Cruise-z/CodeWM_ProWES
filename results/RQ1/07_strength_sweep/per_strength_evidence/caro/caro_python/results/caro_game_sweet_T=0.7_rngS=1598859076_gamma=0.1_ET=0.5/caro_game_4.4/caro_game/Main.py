"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame instance,
    makes exactly nine moves, and returns the game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct a new CaroGame with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)

    # Execute the exact canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's for a win on the 9th move
    moves = [
        (7, 7),  # Move 1: Center of board
        (7, 6),  # Move 2: Left of center
        (7, 8),  # Move 3: Right of center
        (7, 5),  # Move 4: Further left
        (7, 9),  # Move 5: Further right
        (7, 4),  # Move 6: Even further left
        (7, 10), # Move 7: Even further right
        (7, 3),  # Move 8: Extending leftward
        (7, 11), # Move 9: Completing horizontal 5-in-a-row for X
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")
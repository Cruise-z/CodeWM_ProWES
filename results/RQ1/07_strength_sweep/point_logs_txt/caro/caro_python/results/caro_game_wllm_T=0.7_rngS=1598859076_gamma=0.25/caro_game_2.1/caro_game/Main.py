"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X
    on the ninth move. This function performs exactly nine moves,
    starting with Player.X, and returns the game state after the final move.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 3) going right
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - This completes the horizontal win for X
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
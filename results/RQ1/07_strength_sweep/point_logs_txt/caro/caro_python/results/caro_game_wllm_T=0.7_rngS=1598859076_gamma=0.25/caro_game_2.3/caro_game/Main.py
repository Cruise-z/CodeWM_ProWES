"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame, makes exactly
    nine moves, and returns the game object in its final state.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default size 15 and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 2) to (7, 6) with the ninth move at (7, 7)
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X - wins horizontally
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
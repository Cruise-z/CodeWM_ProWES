"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Prints the final game status and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are: (0,0), (0,1), (0,2), (0,3), (0,4), (0,5), (0,6), (0,7), (0,8)
    # This creates a horizontal line of 9 X stones, winning on the 9th move
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    This function performs exactly nine moves as specified in the design:
    1. X plays at (7, 3)
    2. O plays at (7, 4)
    3. X plays at (7, 5)
    4. O plays at (7, 6)
    5. X plays at (7, 7)
    6. O plays at (7, 8)
    7. X plays at (7, 9)
    8. O plays at (7, 10)
    9. X plays at (7, 11) - This completes a horizontal line of 5 X's and wins the game.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct a new game with default size 15 and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), 
        (7, 7), (7, 8), (7, 9), (7, 10), 
        (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
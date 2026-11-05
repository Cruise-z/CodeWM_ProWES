"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs exactly these nine moves:
    1. X at (7, 3)
    2. O at (7, 4)
    3. X at (7, 5)
    4. O at (7, 6)
    5. X at (7, 7)
    6. O at (7, 8)
    7. X at (7, 9)
    8. O at (7, 10)
    9. X at (7, 11) - wins horizontally

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move sequence
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs all moves deterministically
    and returns the game instance in its final state.

    Returns:
        The CaroGame instance after executing the nine moves.
    """
    # Construct game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # These coordinates are chosen to create a horizontal line of 5 stones
    # for Player X on the 9th move
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 5),  # O plays at (7,5)
        (7, 7),  # X plays at (7,7)
        (7, 4),  # O plays at (7,4)
        (7, 8),  # X plays at (7,8)
        (7, 3),  # O plays at (7,3)
        (7, 9),  # X plays at (7,9)
        (7, 2),  # O plays at (7,2)
        (7, 10), # X plays at (7,10) - this creates a horizontal 5-in-a-row
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")
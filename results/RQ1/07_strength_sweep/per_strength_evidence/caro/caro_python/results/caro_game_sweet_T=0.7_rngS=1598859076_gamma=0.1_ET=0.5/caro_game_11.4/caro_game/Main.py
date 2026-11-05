"""Runtime entrypoint for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    This function creates a new CaroGame instance with a 15x15 board 
    and the first player as X, then executes exactly nine moves resulting 
    in a horizontal win for X on the ninth move. Then returns the game state.

    Returns:
        The CaroGame instance in its final state after the_demo.
    """
    # Construct new game with default size of 15 and Player.X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the specified canonical nine-move sequence that
    # horizontally leads to Player.X winning on the ninth move
    horizontal_win_sequence = [
        (7, 2),   # X
        (6, 2),   # O
        (7, 3),   # X
        (6, 3),   # O
        (7, 4),   # X
        (6, 4),   # O
        (7, 5),   # X
        (6, 5),   # O
        (7, 6),   # X - will induce win!
    ]
    
    for row, col in horizontal_win_sequence:
        game.move(row, col)
    
    # Print the final_statusonce asper specifications
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()
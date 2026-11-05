"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The canonical sequence results in X winning with a horizontal line.
    The game starts with Player.X as the first player on a 15x15 board.

    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Construct a new game with the canonical parameters
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the canonical nine-move sequence
    # These positions create a horizontal win for X on the ninth move
    moves: List[tuple[int, int]] = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11)  # X ninth move - this creates a horizontal win
    ]
    
    # Execute each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as per the specification
    print(f"Status: {final_game.status().value}")
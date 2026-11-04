"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    This function performs exactly nine moves and then returns the resulting game state.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default size (15x15) and X going first
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve a horizontal win for X
    # These coordinates represent a horizontal line of 5 X's starting at row 7, col 0
    moves: List[tuple[int, int]] = [
        (7, 0),  # X move
        (6, 0),  # O move
        (7, 1),  # X move
        (6, 1),  # O move
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 4),  # X move - this should create a win for X
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
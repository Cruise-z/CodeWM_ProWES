"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X on the ninth move.
    The game starts with Player.X as the first player on a 15x15 board.

    Returns:
        CaroGame: The game state after completing the canonical moves.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These are coordinates that would form a horizontal line when played by X
    moves: List[tuple[int, int]] = [
        (7, 5),  # Move 1: X plays at (7,5)
        (7, 6),  # Move 2: O plays at (7,6)
        (7, 4),  # Move 3: X plays at (7,4)
        (7, 7),  # Move 4: O plays at (7,7)
        (7, 3),  # Move 5: X plays at (7,3)
        (7, 8),  # Move 6: O plays at (7,8)
        (7, 2),  # Move 7: X plays at (7,2)
        (7, 9),  # Move 8: O plays at (7,9)
        (7, 1),  # Move 9: X plays at (7,1) - this should result in a win
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and get the final game state
    final_game = run_demo()
    
    # Print the final status of the game
    print(f"Status: {final_game.status().value}")
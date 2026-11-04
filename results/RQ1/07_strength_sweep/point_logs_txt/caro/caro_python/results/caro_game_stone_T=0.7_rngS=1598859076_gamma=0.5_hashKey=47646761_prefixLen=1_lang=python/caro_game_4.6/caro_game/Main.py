"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demo is deterministic and printable.
    
    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves create a horizontal line of 5 X's in the first row
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4),  # X places at (0, 4) - wins the game!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
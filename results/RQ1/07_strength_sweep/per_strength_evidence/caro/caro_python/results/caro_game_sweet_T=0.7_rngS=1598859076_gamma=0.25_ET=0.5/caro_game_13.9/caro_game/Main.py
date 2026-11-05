""" entrypoint for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    Executes a fixed sequence of moves that results in a horizontal win 
    for Player X on the ninth move. After executing all moves, returns the 
    completed game state for potential inspection.
    
    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that demonstrates a horizontal win for X
    # These coordinates form a horizontal line for X on row 7, columns 0-4
    moves = [
        (7, 0),  # X
        (7, 1),  # O  
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - winning move, completing horizontal line of 5
    ]
    
    # Execute the demo sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final state
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
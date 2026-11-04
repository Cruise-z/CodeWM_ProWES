"""Entry point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration sequence.
    
    Executes a fixed sequence of moves that results in a horizontal win for X
    on the ninth move. The game state is returned after execution.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence: 9 moves resulting in X win horizontally
    # Positions: (row, col) coordinates for the board
    positions = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - wins here
    ]
    
    # Execute the moves sequentially
    for row, col in positions:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
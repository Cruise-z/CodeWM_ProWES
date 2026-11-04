"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3),
    then places O stones to block and create a potential win, finally placing
    the ninth X stone to win the game.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves: X(7,3), O(7,4), X(7,5), O(7,6), X(7,7), O(7,8), X(7,9), O(7,10), X(7,11)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        CaroGame instance in final state (X_WON after nine moves).
    """
    # Create game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves 1-8: X places stones horizontally
    moves_x = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in moves_x:
        game.move(row, col)
    
    # Move 9: O blocks, then X wins horizontally
    game.move(6, 3)  # O blocks
    game.move(7, 11)  # X wins
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
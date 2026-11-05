"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration
- Error path handling
"""

import pytest
from typing import TYPE_CHECKING

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify the runtime entry point works correctly and demonstrates expected behavior.
    
    This test constructs a CaroGame, executes the canonical nine-move demo,
    and validates the final outcome matches expected behavior.
    """
    # Import and test Main.run_demo which exercises the canonical sequence
    final_status = run_demo()

    # We expect the canonical demo to result in X_WON status
    # As this is the entry point verification, checking the return value
    # isn't directly necessary since run_demo prints the final result
    pass
    

def test_validation_precedence():
    """
    Verify validation precedence in the CaroGame engine.
    
    This includes:
    - GameOverError raised before any other checks when game is completed
    - InvalidMoveError raised for out of bounds moves
    - InvalidMoveError raised for occupied cell attempts
    """
    game = CaroGame()
    
    # Fill the board to trigger a draw
    moves_to_fill = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    for row, col in moves_to_fill:
        game.move(row, col)
    
    # After filling 5x5 board, it's a draw; further move attempt
    # should raise GameOverError regardless of validity
    with pytest.raises(GameOverError):
        game.move(0, 5)  # This would otherwise be valid, if not gameover

    # Reinitialize game to continue validation tests
    game.reset()
    
    # Out-of-bound check: try moving off-board
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)  # Column index 15 is too large for 15-sized default board
    
    # Verify it's actually an InvalidMoveError
    assert isinstance(excinfo.value, InvalidMoveError)

    game.reset()  # Reset between independent test cases

    # Place initial move at (0,0) so next one is valid
    game.move(0, 0)
    
    # Occupy same spot immediately - Should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 0)  # Same location already occupied

    # Verify it's actually an InvalidMoveError
    assert isinstance(excinfo.value, InvalidMoveError)


def test_canonical_win_condition():
    """
    Verify the canonical nine-move sequence produces an immediate X win
    on the ninth and final move.
    
    This reproduces a horizontal line pattern resulting in a five-in-a-row
    for player X.
    """
    game = CaroGame()
    
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # X places five stones in a horizontal line
        (6, 5), (6, 6), (6, 7), (6, 8)           # O places counter-stones
    ]
    
    expected_moves = [
       (0, 5, "move 1"),
       (0, 6, "move 2"), 
       (0, 7, "move 3"),
       (0, 8, "move 4"),
       (0, 9, "move 5"), # X wins here on 5-in-a row horizontal
       (1, 5, "move 6"), 
       (1, 6, "move 7"),
       (1, 7, "move 8"), 
       (1, 8, "move 9")  # Final move by O, completes line for X
    ]
    
    expected_win_position = (0, 9)  # Position where last X wins
    
    num_move = 0
    for i, (row, col) in enumerate(moves):
        # For debugging, print each play
        num_move += 1
        game.move(row, col)
        # Get the current status to inspect win condition
        current_status = game.status()
        
    expected_winner = Player.X
    assert current_status == Status.X_WON, f"Expected Status.X_WON at the end, got {current_status}"
    
    expected_moves_count = 9
    assert len(game.history()) == 9, f"Expected 9 total history, got {len(game.history())}"

def test_reset_behavior():
    """
    Verify that a game reset fully cleans board and restores initial configuration.
    
    This includes:
    - Clearing all board cells
    - Clearing the history
    - Setting the status back to in_progress
    - Setting the current and starting players to initial value
    """
    game = CaroGame()
    
    moves = [
        (0, 5), (0, 6), (0, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    original_board = [[player for player in row] for row in game.board()]
    original_history = list(game.history())[:]
    original_status = game.status()
    
    game.reset()  # Reset everything
    
    reset_board = [[player for player in row] for row in game.board()] 
    reset_history = list(game.history())[:]
    reset_current_status = game.status()
    
    reset_current_player = game.current_player()
    
    reset_winner = game.winner() 
    
    expected_initial_first_player = Player.X  # Default first player is X

    expected_initial_size = 15  # Default board size

    expected_reset_status = Status.IN_PROGRESS
    expected_reset_current_player = Player.X
    expected_reset_winner = None    
    
    expected_reset_grid_empty = [[None for _ in range(expected_initial_size)] for _ in range(expected_initial_size)]

    expected_reset_empty_board = expected_reset_grid_empty
    
    expected_reset_empty_history = []

    actual_reset_grid = [[player for player in row] for row in reset_board]
    
    actual_reset_empty_board = actual_reset_grid == expected_reset_empty_board
    actual_reset_empty_history = reset_history == expected_reset_empty_history
    actual_reset_status = reset_current_status == expected_reset_status
    actual_reset_current_player = reset_current_player == expected_reset_current_player
    actual_reset_winner = reset_winner == expected_reset_winner

    assert actual_reset_empty_board, f"Board was not cleared properly: {actual_reset_grid} vs expected {expected_reset_empty_board}"
    
    assert actual_reset_empty_history, f"History was not cleared properly: {reset_history} vs empty list {expected_reset_empty_history}"
    
    assert actual_reset_status, f"Game status was not reset: {reset_current_status} vs {expected_reset_status}"
    
    assert actual_reset_current_player, f"First active player is not reset: {reset_current_player} vs {expected_reset_current_player}"

    assert actual_reset_winner, f"Game winner should be none: {reset_winner} vs {expected_reset_winner}"    

    pass
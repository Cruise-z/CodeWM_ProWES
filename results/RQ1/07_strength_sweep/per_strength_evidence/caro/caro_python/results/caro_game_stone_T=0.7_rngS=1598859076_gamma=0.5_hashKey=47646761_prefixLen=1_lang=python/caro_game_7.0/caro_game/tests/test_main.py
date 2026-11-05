"""
Automated tests for the Caro game main entry point and core behaviors.

This module ensures that the canonical demo in Main.py correctly
executes, produces expected outcomes, and validates core rules
including game state transitions, validation precedence, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """
    Verify the canonical demo sequence runs and reaches X_WON status.
    
    This test checks that:
    - run_demo successfully constructs and plays the canonical sequence
    - Final game status is X_WON
    - Game board reflects the expected moves
    - Current player is reset to initial after game end
    """
    final_game = run_demo()
    
    # Verify the final outcome
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the expected moves
    board = final_game.board()
    
    # Expected moves: X in (0, 0), (0, 2), (0, 4), (0, 6), (0, 8)
    expected_positions = [(0, 0), (0, 2), (0, 4), (0, 6), (0, 8)]
    for row, col in expected_positions:
        assert board[row][col] == Player.X, f"Expected X at position ({row}, {col})"
    
    # Expected moves: O in (0, 1), (0, 3), (0, 5), (0, 7)
    expected_positions = [(0, 1), (0, 3), (0, 5), (0, 7)]
    for row, col in expected_positions:
        assert board[row][col] == Player.O, f"Expected O at position ({row}, {col})"
    
    # Verify the history contains exactly 9 moves
    moves = final_game.history()
    assert len(moves) == 9
    
    # Verify the final player is X (who made last move)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """
    Ensure validation order is respected: GameOverError before any other checks.
    
    This covers the rule where if game is completed, any further move attempt
    raises GameOverError regardless of validity.
    """
    game = run_demo()

    # After game has finished, any attempt should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 9)
    
    assert "Cannot make a move in a completed game" in str(excinfo.value)


def test_out_of_bounds_move_raises_invalid_move_error() -> None:
    """
    Verify that moves outside the board bounds raise InvalidMoveError.
    
    This should happen even if board position is otherwise valid (like
    unfilled) if out of board bounds.
    """
    game = CaroGame()
    
    # Out-of-bounds coordinates
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)  # Beyond the 15x15 board limit
    
    assert "out of board bounds" in str(excinfo.value)


def test_occupied_cell_move_raises_invalid_move_error() -> None:
    """
    Verify that moves to occupied cell raise InvalidMoveError.
    
    This should happen even during IN_PROGRESS games.
    """
    game = CaroGame()
    
    # Occupy position (0, 5) with X
    game.move(0, 5)
    
    # Trying the same position should raise error
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 5)
    
    assert "already occupied" in str(excinfo.value)


def test_reset_behavior() -> None:
    """
    Validate reset clears game to pristine initial state.
    
    This includes:
    - Clear empty board
    - Clear history
    - Clear winner
    - Set status back to in_progress
    - Set current player to original starter
    """
    game = run_demo()

    game.reset()  # Reset the previously won game
    
    # Verify board is now empty
    initial_board = game.board()
    
    rows, cols = len(initial_board), len(initial_board[0]) if initial_board else 0
    for i in range(rows):
        for j in range(cols):
            assert initial_board[i][j] is None, f"Expected empty at position ({i},{j})"
            
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to in_progress
    assert game.status() == Status.IN_PROGRESS

    # Verify the current player is reset to original starter (Player.X)
    assert game.current_player() == Player.X

    # Verify the_winner is reset to None
    assert game.winner() is None
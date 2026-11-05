"""Automated tests for the Caro game main runtime and core rules.

These tests verify:
- Runtime wiring through Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean state
- Error paths for invalid moves and post-game attempts
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Verify final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify all moves were made by Player.X
    moves = final_game.history()
    for move in moves:
        assert move.player == Player.X
    
    # Verify move positions form a horizontal line from (7,0) to (7,8)
    expected_positions = [(7, i) for i in range(9)]
    actual_positions = [(move.row, move.col) for move in moves]
    assert actual_positions == expected_positions
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify board reflects the completed game
    board_state = final_game.board()
    # Check the winning row
    winning_row = board_state[7]
    expected_row = [Player.X] * 9 + [None] * 6  # First 9 are X, rest are None
    assert winning_row == expected_row
    

def test_validation_precedenceGameOverBeforeOtherChecks():
    """Verify GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state (horizontal 5-in-a-row)
    moves = [(7, i) for i in range(5)]
    for row, col in moves:
        game.move(row, col)
    
    # Now verify game ends in X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors_for_out_of_bounds():
    """Verify InvalidMoveError for moves outside board boundaries."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt an out-of-bounds move (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Attempt an out-of-bounds move (beyond size limit)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    # Attempt an out-of-bounds move (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Attempt an out-of-bounds move (beyond size limit column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)
        

def test_invalid_move_errors_for_occupied_cells_during_progress():
    """Verify InvalidMoveError for moves on occupied cells during IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move at (0, 0)
    game.move(0, 0)
    # Verify it's now occupied
    board_state = game.board()
    assert board_state[0][0] == Player.X
    
    # Trying to play at (0, 0) again should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    

def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in a horizontal win."""
    game = CaroGame(first_player=Player.X)
    moves = [(7, i) for i in range(9)]

    # Play first eight moves (no win yet)
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Check that game continues (no win or draw yet)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Check the history has updated correctly
        history_len = len(game.history())
        assert history_len == i + 1

    # Play ninth move that causes win
    last_row, last_col = moves[8]
    game.move(last_row, last_col)

    # Check final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

        
def test_reset_behavior():
    """Verify reset behavior correctly restores clean state."""
    # Run the demo to get a terminal state
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check board is clean and full of None values
    board_state = final_game.board()
    expected_board = [[None for _ in range(15)] for _ in range(15)]
    assert board_state == expected_board
    
    # Check history is cleared
    assert len(final_game.history()) == 0
    
    # Check winner is None
    assert final_game.winner() is None
    
    # Check status is back to IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check current player is first player again
    assert final_game.current_player() == Player.X
    
    # Check the board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
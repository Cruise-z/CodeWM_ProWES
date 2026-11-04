"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied cells
- Reset behavior restoring clean initial state
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical nine-move demo runs correctly and ends with X_WON."""
    # Run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the current player is still X (game ended, so player hasn't changed)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to win the game
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins on 9th move
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and empty, GameOverError takes precedence
    # We need a valid empty position on the board
    # Since the board is 15x15, (0, 0) is valid, but the game is over
    # So this is expected to fail with GameOverError, not InvalidMoveError
    
    # Ensure that invalid positions are caught properly when game is in progress
    game2 = CaroGame()
    # Try to move outside bounds when game is in progress
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to move to occupied cell when game is in progress
    game2.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # This cell is now occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame()
    
    # Make first 8 moves (no win)
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Make the 9th move which should result in a win for X
    game.move(7, 1)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should now have 9 moves
    assert len(game.history()) == 9
    
    # Confirm the winning move was recorded
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 1
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change the state
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after three moves
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should start with X again
    
    # Board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # The first player should be restored
    assert game._first_player == Player.X


def test_invalid_moves_during_game():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds for 15x15 board
    
    # Try to make a valid move first
    game.move(7, 7)  # Valid move
    
    # Now try to make the same move again (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Try to make another valid move
    game.move(7, 6)  # Valid move
    
    # Try to make an invalid move (occupied by previous move)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
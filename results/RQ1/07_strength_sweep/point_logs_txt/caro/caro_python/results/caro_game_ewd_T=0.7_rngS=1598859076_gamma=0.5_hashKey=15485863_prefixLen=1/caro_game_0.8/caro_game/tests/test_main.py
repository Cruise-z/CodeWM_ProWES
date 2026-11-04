"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game,
including runtime wiring, validation precedence, canonical wins,
and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][6] == Player.X
    assert board[7][7] == Player.X
    assert board[7][8] == Player.X
    assert board[7][9] == Player.X
    assert board[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even valid moves should fail because game is over
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Attempting to move on an occupied cell should still raise InvalidMoveError
    # even when game is over (GameOverError should take precedence)
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for various invalid conditions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on same cell
    
    # Make a few more valid moves to get past initial state
    game.move(6, 6)
    game.move(7, 8)
    game.move(6, 8)
    
    # Now try to play on already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell is already occupied by Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves (no win expected)
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move that should result in horizontal win for X
    game.move(7, 10)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history is correct
    assert len(game.history()) == 9
    assert game.history()[8].row == 7
    assert game.history()[8].col == 10
    assert game.history()[8].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change game state
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has ended
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
    
    # Verify that we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
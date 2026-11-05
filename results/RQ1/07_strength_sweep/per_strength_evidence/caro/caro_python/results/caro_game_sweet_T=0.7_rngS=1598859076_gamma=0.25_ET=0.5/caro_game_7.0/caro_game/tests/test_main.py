"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final state is a win for X
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify that the last move was made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations if game is over."""
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4)]  # X, O, X, O, X
    for row, col in moves:
        game.move(row, col)
    
    # Now X should have a winning streak (horizontal) 
    # Make one more move to trigger X win
    game.move(7, 3)  # X positions 9, which makes a line of 5
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game is over, so it cannot accept invalid moves either
    with pytest.raises(GameOverError):
        game.move(10, 10)  # out of bounds but irrelevant as game is over


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for various invalid conditions."""
    game = CaroGame()
    
    # Valid initial move
    game.move(7, 7)  # X
    
    # Invalid: out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # out of bounds column
    
    # Invalid: move on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # occupied by previous move

    # Game is still in progress, should be able to make valid move to make sure that the error is
    # working correctly
    game.move(7, 8)  # O

    
def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specified canonical nine-move sequence that creates a horizontal win for X."""
    game = CaroGame()
    
    # Move positions: (row, col), player alternates starting with X
    moves = [
        (7, 6),   # X
        (7, 7),   # O
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),  # O
        (7, 2),   # X - X wins by horizontal line of 5
    ]
    
    # Play through to 8 moves, should be in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
    # Game should still be in progress on eighth move
    assert game.status() == Status.IN_PROGRESS
    
    # Make winning move, should result in X win
    winning_row, winning_col = moves[8]
    game.move(winning_row, winning_col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that the reset method properly resets the game state."""
    game = CaroGame()
    
    # Make some moves, make sure it goes non-initial (but not finished, or else it'll reset at the start)
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    
    # Store initial state for comparison
    initial_board = game.board()
    initial_current_player = game.current_player()
    initial_status = game.status()
    initial_winner = game.winner()
    initial_history = game.history()
    
    # Reset the game
    game.reset()
    
    # Check that board is reset correctly
    assert game.board() != initial_board  # Not the same reference (different objects)
    expected_empty_board = [[None] * 15 for _ in range(15)]
    assert game.board() == expected_empty_board
    
    # Check that other properties are reset correctly
    assert game.current_player() == initial_current_player
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []
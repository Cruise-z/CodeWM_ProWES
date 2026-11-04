"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the game is no longer in progress
    assert game.status() != Status.IN_PROGRESS


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move when game is not in progress (should raise GameOverError)
    # But we need to first finish the game to reach a non-IN_PROGRESS state
    # Let's play a full game to get to a terminal state
    moves_to_win = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now try to make another move after game has ended
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game for next test
    game.reset()
    
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test InvalidMoveError for occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves should lead to a horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win here
    ]
    
    # Make first 8 moves and check no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the ninth move that should result in a win
    game.move(7, 2)
    
    # Check that game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves to change the state
    game.move(7, 7)
    game.move(7, 8)
    
    # Store original state
    original_board = game.board()
    original_history = game.history()
    original_player = game.current_player()
    original_status = game.status()
    original_winner = game.winner()
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check that history is empty
    assert game.history() == []
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is the first player
    assert game.current_player() == Player.O
    
    # Check that the board size is preserved
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15
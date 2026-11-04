"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct configuration
    board = final_game.board()
    # Check that the winning move (7,9) is placed by X
    assert board[7][9] == Player.X
    # Check that the board is full (after 9 moves)
    assert sum(row.count(None) for row in board) == 15*15 - 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    
    # Make moves until game ends (9 moves to win for X)
    moves = [
        (7, 5),  # X
        (7, 4),  # O
        (7, 6),  # X
        (7, 3),  # O
        (7, 7),  # X
        (7, 2),  # O
        (7, 8),  # X
        (7, 1),  # O
        (7, 9),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Player O's turn before win


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for various invalid conditions."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X."""
    game = CaroGame()
    
    # The sequence that leads to win
    moves = [
        (7, 5),  # X
        (7, 4),  # O
        (7, 6),  # X
        (7, 3),  # O
        (7, 7),  # X
        (7, 2),  # O
        (7, 8),  # X
        (7, 1),  # O
        (7, 9),  # X - win
    ]
    
    # Check each move
    for i, (row, col) in enumerate(moves):
        # Before the win, status should be IN_PROGRESS
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        elif i == len(moves) - 1:
            # On the win move, check status changes immediately
            game.move(row, col)
            assert game.status() == Status.X_WON
            return
        else:
            # This shouldn't happen
            assert False, "Too many moves"
        game.move(row, col)
        
    # After all moves, should have a win
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    game = CaroGame()
    
    # Make several moves to put game in non-initial state
    moves = [
        (0, 0),
        (1, 1),
        (2, 2),
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Player O's turn after 3 moves
    assert len(game.history()) == 3
    # Board should not be empty anymore
    board = game.board()
    assert board[0][0] == Player.X
    assert board[1][1] == Player.O
    assert board[2][2] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    # Board should be completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
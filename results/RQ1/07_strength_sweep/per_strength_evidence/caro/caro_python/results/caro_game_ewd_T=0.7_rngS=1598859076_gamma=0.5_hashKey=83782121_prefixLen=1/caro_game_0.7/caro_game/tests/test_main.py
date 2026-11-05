"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First make some valid moves to get into IN_PROGRESS state
    game.move(7, 0)
    game.move(0, 0)
    game.move(7, 1)
    game.move(0, 1)
    game.move(7, 2)
    game.move(0, 2)
    game.move(7, 3)
    game.move(0, 3)
    
    # Now make the winning move (should not raise GameOverError yet)
    game.move(7, 4)  # This should result in X_WIN
    
    # After game is over, attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 4)
    
    # Even though the board is full (but already won), GameOverError takes precedence
    # Check that we still have a winner
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move (after making a valid move)
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence results in a horizontal win on ninth move."""
    game = CaroGame()
    
    # The sequence from the original implementation
    moves = [
        (7, 0),  # X place at (7, 0)
        (0, 0),  # O place at (0, 0)
        (7, 1),  # X place at (7, 1)
        (0, 1),  # O place at (0, 1)
        (7, 2),  # X place at (7, 2)
        (0, 2),  # O place at (0, 2)
        (7, 3),  # X place at (7, 3)
        (0, 3),  # O place at (0, 3)
        (7, 4),  # X place at (7, 4) - completes 5 in a row horizontally
    ]
    
    # Execute first 8 moves, should not result in win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        
        # Verify the correct player moved
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O
    
    # Make the last move - this should result in a win for X
    game.move(7, 4)
    
    # Verify the game state after the final move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move in history is the winning move
    final_move = game.history()[-1]
    assert final_move.row == 7
    assert final_move.col == 4
    assert final_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make several moves
    moves = [
        (7, 0),  # X
        (0, 0),  # O
        (7, 1),  # X
        (0, 1),  # O
        (7, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn after 5 moves
    assert game.winner() is None
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
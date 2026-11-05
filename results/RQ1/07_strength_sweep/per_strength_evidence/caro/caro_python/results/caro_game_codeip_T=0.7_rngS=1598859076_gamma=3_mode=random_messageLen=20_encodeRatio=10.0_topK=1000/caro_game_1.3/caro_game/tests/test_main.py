"""Automated tests for the Caro game runtime and core rules."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11
    
    # Verify winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Out of bounds


def test_invalid_move_errors():
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Col too large
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame()
    
    # Make first 8 moves (no win yet)
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress after 8 moves
    assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that causes X to win
    game.move(7, 11)  # X - wins!
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves
    assert len(game.history()) == 9
    
    # Verify the winning move
    winning_move = game.history()[-1]
    assert winning_move.player == Player.X
    assert winning_move.row == 7
    assert winning_move.col == 11


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after X's move
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should start with first player again
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game with X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves in the history belong to Player.X (since only X plays in the demo)
    for move in final_game.history():
        assert move.player == Player.X
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify current player is Player.O (since X just won and the turn was meant to switch, 
    # but in this game the turn doesn't switch after a win)
    assert final_game.current_player() == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(0, 0)
    
    # Then attempt to make another move when the game is over (should raise GameOverError, 
    # even though the coordinates would otherwise be valid)
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game.""" 
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during an IN_PROGRESS game."""
    game = CaroGame()
    
    # Make one move
    game.move(0, 0)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # First 8 moves - no win expected
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3)]
    for row, col in moves:
        game.move(row, col)
        
        # Check that game is still IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move - should result in a win for X
    game.move(0, 4)  # This should create a horizontal line of 5
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves now
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves first
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    
    # Check initial game status
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X just played
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Now reset
    game.reset()
    
    # Check that the board is reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    
    # Check board state (empty grid)
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot)
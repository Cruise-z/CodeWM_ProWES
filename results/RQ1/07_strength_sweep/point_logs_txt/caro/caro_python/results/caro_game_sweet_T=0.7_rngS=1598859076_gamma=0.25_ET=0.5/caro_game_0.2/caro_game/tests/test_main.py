"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in final_game.history():
        assert move.player == Player.X
    
    # Verify the last move was at (7, 8)
    assert final_game.history()[-1].row == 7
    assert final_game.history()[-1].col == 8


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and make moves to win
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Play all moves to get a win
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is in bounds and empty, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win should occur
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Make the 9th move - this should cause X to win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should now contain 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset returns game to initial clean state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X went first, so O should be current
    
    # Reset the game
    game.reset()
    
    # Game should now be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be first player again
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_game_over_error_raised_after_win():
    """Test that GameOverError is properly raised after a win."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify win occurred
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_error_on_occupied_cell():
    """Test that InvalidMoveError is raised when trying to occupy an occupied cell."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move
    game.move(0, 0)
    
    # Trying to make another move at the same location should fail
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Ensure game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
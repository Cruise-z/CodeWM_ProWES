"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    canonical_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                       (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Attempt to make another move after game end should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that out-of-bounds moves raise InvalidMoveError during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to place at invalid location (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to place at invalid location (beyond board edge)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied():
    """Test that trying to occupy an already filled cell raises InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Place a stone
    game.move(7, 0)
    
    # Try to place at the same position again
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)


def test_canonical_nine_move_win():
    """Test the exact canonical nine-move horizontal X win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play first eight moves without winning
    for i in range(8):
        game.move(7, i)
        
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Play ninth move, which results in a win for X
    game.move(7, 8)  # This should be the winning move
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset functionality properly resets the game to initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Now reset
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is completely empty
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot)
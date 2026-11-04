"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo and verify the final state
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct configuration
    board = final_game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    assert board[7][5] == Player.O
    assert board[7][6] == Player.O
    assert board[7][7] == Player.O
    assert board[7][8] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and finish it
    game = CaroGame()
    # Make moves to trigger a win for X
    game.move(7, 0)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 2)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 8)
    game.move(7, 4)  # X wins
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game 
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column
        
    # Try to make a move on an already occupied cell  
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied


def test_canonical_nine_move_win():
    """Test that canonical sequence leads to X win only on 9th move."""
    # Start a fresh game 
    game = CaroGame()
    
    # Sequential moves - no win before 9th
    moves = [
        (7, 0),  # X  
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        # (7, 4)  # X - this is the winning move
    ]
    
    # Check game state remains in progress after each move (but not before last)
    for i, (row, col) in enumerate(moves[:-1]):  # Exclude final move
        game.move(row, col) 
        assert game.status() == Status.IN_PROGRESS
    
    # Final move should result in win for X
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores game to clean initial state.""" 
    # Start a game, make moves, then reset
    game = CaroGame()
    
    # Make several moves to put game into progress state
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 5)
    game.move(7, 6)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O  # X went first
    
    # Perform reset
    game.reset()
    
    # Verify game state restored to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Test that Main.run_demo executes correctly and produces expected result."""
    # Run the demo from Main
    final_game = run_demo()
    
    # Verify game state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check the history has exactly nine moves
    moves = final_game.history()
    assert len(moves) == 9
    
    # Check the last move was indeed at (7, 2)
    last_move = moves[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedenceGameOverError():
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a winning state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)


def test_validation_precedenceInvalidMoveError_bounds():
    """Test that out-of-bounds move raises InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get halfway through the demo sequence 
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Try an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Row out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Column out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Negative column


def test_validation_precedenceInvalidMoveError_occupied():
    """Test that occupied cell raises InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get halfway through the demo sequence 
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Try to place on an occupied spot - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Cell is occupied


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves (no win yet)
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10)]
    for i, (r, c) in enumerate(moves):
        game.move(r, c)
        # Check that no win or draw occurs until the 9th move  
        if i < 7:
            assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that should cause X to win
    game.move(7, 2)
    # Check the win occurred
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Verify reset() properly resets game to initial conditions."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to get non-initial state
    moves = [(7, 6), (7, 7), (7, 5), (7, 8)]
    for r, c in moves:
        game.move(r, c)
    
    # Reset game
    game.reset()
    
    # Check board is clear
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Check history cleared
    assert len(game.history()) == 0
    
    # Check game state is back to initial conditions  
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
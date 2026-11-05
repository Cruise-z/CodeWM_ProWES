"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py's Demo correctly sets up and runs the game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in X_WON and ends the game
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Even if we try an in-bounds, unoccupied move, it should still error
    another_game = CaroGame()
    another_game.move(0, 0)  # Valid Move
    another_game.move(1, 1)  # Valid Move
    another_game.move(0, 1)  # Valid Move
    another_game.move(1, 2)  # Valid Move
    another_game.move(0, 2)  # Valid Move
    another_game.move(1, 3)  # Valid Move
    another_game.move(0, 3)  # Valid Move
    another_game.move(1, 4)  # Valid Move
    another_game.move(0, 4)  # This one will bring X to 5 in a row -> X_WON and game over
    
    # Now test GameOverError is correctly raised 
    with pytest.raises(GameOverError):
        another_game.move(0, 5)



def test_canonical_nine_move_horizontal_win():
    """Test sequential plays from Main.py's Demo to validate win only on seventh move."""
    game = CaroGame()
    
    # Play through to move 8 (zero-indexed) 
    demo_moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(demo_moves):
        game.move(row, col)
        # No win should occur before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Now place the ninth (the win-making) stone.
    game.move(7, 10) 
    
    # X should have won by now because we placed five in a row vertically
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the game correctly resets to initial state."""
    demo_game = run_demo()
    
    # Reset the game 
    demo_game.reset()
    
    # Check that board is empty (no moves have been added) 
    expected_board = [[None] * 15 for _ in range(15)]
    assert demo_game.board() == expected_board
    
    # Check that the history is reset   
    assert demo_game.history() == []
    
    # Check that the game state is reset correctly
    assert demo_game.status() == Status.IN_PROGRESS
    assert demo_game.winner() is None
    assert demo_game.current_player() == Player.X


def test_invalid_move_errors():
    """Test behavior of InvalidMoveError on all conditions."""
    game = CaroGame()
    
    # Invalid: out of bounds (row above limit)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)   # out of bounds row 

    # Invalid: out of bounds (column below limit)"
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)   # out of bounds col
    
    # Invalid: out of bounds (row below limit)"
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)   # out of bounds row 

    # Invalid: out of bounds (column above limit)"
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)   # out of bounds col
    
    # Valid Move
    game.move(0, 0)   # Valid Move
    valid_player = game.current_player()

    # Invalid: Trying to place again on existing stone      
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)   # occupied cell
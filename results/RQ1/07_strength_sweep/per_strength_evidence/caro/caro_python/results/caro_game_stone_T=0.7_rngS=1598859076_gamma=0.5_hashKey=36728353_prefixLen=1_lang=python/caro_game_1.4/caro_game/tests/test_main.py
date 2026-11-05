"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test that InvalidMoveError is raised for out-of-bounds
    game2 = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Test that InvalidMoveError is raised for occupied cell
    game3 = CaroGame(first_player=Player.X)
    game3.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game3.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should not result in a win until the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # On the 9th move, X should win
    game.move(7, 10)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in a finished state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
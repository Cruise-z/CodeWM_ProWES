"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play until game ends (let's say with a draw)
    # We'll play 22 moves to get close to a draw and then try to make another move
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10), (7, 5),
        (7, 4), (7, 3), (7, 2), (7, 1), (7, 0),
        (6, 5), (6, 4), (6, 3), (6, 2), (6, 1),
        (6, 0), (5, 5)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
        
    # Now game should be in progress since we haven't reached 225 cells (15*15) yet
    # But let's simulate a win scenario to make sure GameOverError is raised properly
    # First, let's play another move to ensure game is won by X
    game.move(7, 11)
    
    # At this point, if the game is over, any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no win expected)
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, there should be no win
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move, which should result in a win
    game.move(7, 10)
    
    # Verify that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # State should be back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to make a move when game is over
    # First, make enough moves to create a win
    game2 = CaroGame()
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves_to_win:
        game2.move(row, col)
        
    # At this point game2 should be won by X, so any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game2.move(0, 0)
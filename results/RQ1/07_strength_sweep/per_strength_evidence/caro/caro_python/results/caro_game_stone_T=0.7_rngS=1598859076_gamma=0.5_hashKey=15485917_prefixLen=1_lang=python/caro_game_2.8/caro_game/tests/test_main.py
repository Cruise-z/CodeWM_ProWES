"""Automated tests for the Caro game runtime and core behavior."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    # Make moves to end the game
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This move should win for X
    
    # Game should now be over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    game.move(7, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play first eight moves without a win
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move: X wins horizontally
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    history = game.history()
    assert len(history) == 9
    assert all(isinstance(m, Move) for m in history)
    

def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    
    # Reset the game
    game.reset()
    
    # Check initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check board is empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # Check first player is restored
    assert game.current_player() == Player.X
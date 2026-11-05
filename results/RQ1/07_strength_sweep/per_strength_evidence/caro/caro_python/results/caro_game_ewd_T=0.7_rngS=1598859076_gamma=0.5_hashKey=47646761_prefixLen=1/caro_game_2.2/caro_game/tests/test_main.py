"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is O (since X went first and moved 9 times)
    assert game.current_player() == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Make a few moves to get into progress state
    game.move(7, 6)
    game.move(6, 6)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Win the game with the next move
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This move makes 5 in a row for X
    
    # Game should now be won
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the board hasn't changed
    assert game.board()[7][9] == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 5)  # This move completes the five-in-a-row for X horizontally
    ]
    
    # Make first eight moves (should not result in a win)
    for i, (row, col) in enumerate(moves[:-1], 1):
        game.move(row, col)
        # After each of the first 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should grow with each move
        assert len(game.history()) == i
    
    # On the ninth move, X should win
    game.move(*moves[-1])
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Should be O's turn but game is over


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to change the state
    game.move(7, 6)
    game.move(6, 6)
    
    # Verify game has changed states
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
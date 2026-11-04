"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the moves
    board_state = final_game.board()
    assert board_state[0][0] == Player.X  # First move
    assert board_state[0][4] == Player.X  # Winning move
    assert board_state[1][0] == Player.O  # Second move
    assert board_state[1][4] is None      # Not occupied


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game that ends in a win
    game = run_demo()
    
    # Verify that attempting to move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)  # Should fail because game is over


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence produces a horizontal win on the ninth move."""
    # Start a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Sequence that results in X winning horizontally
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Creates a line of 5 X's horizontally
    ]
    
    # Play the first 8 moves, expecting game to be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move, expecting X to win
    game.move(0, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset returns the game to its initial clean state."""
    # Start a game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
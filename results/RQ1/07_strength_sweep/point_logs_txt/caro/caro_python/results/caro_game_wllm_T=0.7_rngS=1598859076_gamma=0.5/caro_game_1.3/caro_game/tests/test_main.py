"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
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
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to X winning horizontally
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should win
    ]
    
    # Play first 8 moves, check no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the ninth move, should result in win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Store initial state details
    initial_board = original_game.board()
    initial_status = original_game.status()
    initial_winner = original_game.winner()
    initial_history = original_game.history()
    initial_current_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Verify reset state matches initial state
    assert original_game.board() == initial_board
    assert original_game.status() == initial_status
    assert original_game.winner() == initial_winner
    assert original_game.history() == initial_history
    assert original_game.current_player() == initial_current_player
    
    # Verify the board is actually empty
    assert original_game.board()[0][0] is None
    assert original_game.board()[1][1] is None
    
    # Verify the history is empty
    assert len(original_game.history()) == 0
    
    # Verify the status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify the winner is None
    assert original_game.winner() is None
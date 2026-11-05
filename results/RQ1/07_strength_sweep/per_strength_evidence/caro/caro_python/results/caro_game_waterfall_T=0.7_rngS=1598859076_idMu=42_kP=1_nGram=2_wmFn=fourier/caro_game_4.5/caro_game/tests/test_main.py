"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and produces expected final state."""
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Attempting to make a move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Trying to move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedenceInvalidMoveError_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Trying to move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make eight moves (no win yet)
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10),  # O eighth
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Make sure no win occurred before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Make ninth move that should cause X to win
    game.move(7, 2)
    # Check that game now shows X winning
    assert game.status() == Status.X_WON
    # Check that winner is properly recorded
    assert game.winner() == Player.X
    
    # Check the history has correct number of moves and last one was X's win
    moves_history = game.history()
    assert len(moves_history) == 9
    last_move = moves_history[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_reset_behavior() -> None:
    """Test that reset() restores the game to initial clean state."""
    # Run the demo to get a completed game
    original_game = run_demo()
    
    # Reset it
    original_game.reset()
    
    # Check board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history is clear
    assert len(original_game.history()) == 0
    
    # Check game status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check winner is None
    assert original_game.winner() is None
    
    # Check current player is first player
    assert original_game.current_player() == Player.X
    
    # Check that we can still make moves
    original_game.move(7, 7)
    assert original_game.status() == Status.IN_PROGRESS
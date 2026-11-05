"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the canonical demo runs correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    # First make a move to progress the game
    game.move(7, 7)
    # Now try to make another move after game is over - should raise GameOverError
    game.move(7, 8)
    # At this point, the game should be in progress, but let's finish it
    # Make moves until someone wins or draw
    while game.status() == Status.IN_PROGRESS:
        try:
            game.move(8, 8)
        except InvalidMoveError:
            # If we hit an occupied cell, try a different spot
            game.move(8, 9)
    # Now the game should be over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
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
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should result in a horizontal win for X on move 9
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # X places 5 stones horizontally
        (6, 6), (6, 7), (6, 8), (6, 9),           # O blocks, but not enough to prevent X win
    ]
    
    # Execute first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Execute the 9th move that should result in a win
    game.move(6, 10)  # This completes a horizontal line for X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
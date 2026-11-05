"""Test cases for the main Caro game demo and core functionality."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and let it end in X_WIN
    game: Final[CaroGame] = run_demo()
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out of bounds moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Try to make move outside board boundaries - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 7)
    
    # Try to make move at same position - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in horizontal win only on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical moves for a horizontal X win
    moves: Final[list[tuple[int, int]]] = [
        (7, 7), (7, 6), (7, 8), (7, 5),
        (7, 9), (7, 4), (7, 10), (7, 3),
        (7, 11)  # This move completes the line of 5
    ]
    
    # Play first 8 moves - none should result in win
    for i in range(8):
        game.move(*moves[i])
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move - this should result in X_WIN
    game.move(*moves[8])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game: Final[CaroGame] = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Should have no winner
    assert game.winner() is None
    
    # Current player should be first player
    assert game.current_player() == Player.X
    
    # Should begin with X as first player again
    assert game._first_player == Player.X  # Accessing private member for test only
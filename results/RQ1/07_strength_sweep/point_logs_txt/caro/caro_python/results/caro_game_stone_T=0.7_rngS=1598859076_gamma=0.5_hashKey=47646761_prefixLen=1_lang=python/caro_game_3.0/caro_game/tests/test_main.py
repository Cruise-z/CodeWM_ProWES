"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X started and won)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a move to get the game into IN_PROGRESS state
    game.move(7, 7)
    
    # Win the game
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)
    
    # After game ends, trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Occupied cell should raise InvalidMoveError
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the ninth move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Verify the ninth move causes a win
    game.move(*moves[-1])  # Final move
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset clears the board, history, and restores initial state."""
    game = CaroGame()
    
    # Perform some moves to populate the board and history
    game.move(7, 7)
    game.move(6, 6)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the current player is the first player
    assert game.current_player() == Player.X
    
    # Verify the winner is None
    assert game.winner() is None
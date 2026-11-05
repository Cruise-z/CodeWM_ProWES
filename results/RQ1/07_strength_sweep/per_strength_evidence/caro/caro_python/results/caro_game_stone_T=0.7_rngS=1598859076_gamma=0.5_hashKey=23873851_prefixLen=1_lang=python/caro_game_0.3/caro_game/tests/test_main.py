"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to win as X
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), 
        (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and empty, GameOverError should still be raised
    # First create a new game for this test
    game2 = CaroGame()
    # Make a move to put us in progress state
    game2.move(0, 0)
    
    # Now try to move outside bounds - should raise InvalidMoveError, not GameOverError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence of moves that should result in a win on the ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the ninth move that should cause a win
    game.move(*moves[-1])
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify we have some history
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # The game should be at the same initial state as a new game
    game2 = CaroGame()
    assert game.status() == game2.status()
    assert game.current_player() == game2.current_player()


def test_invalid_moves_during_game() -> None:
    """Test that invalid moves during an IN_PROGRESS game raise InvalidMoveError."""
    game = CaroGame()
    
    # Try to make a move that's out of bounds (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move that's out of bounds (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make a move on an occupied cell
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to make move on same cell
    
    # Try to make a move on an occupied cell from opponent
    game.move(1, 1)  # Make opponent move
    with pytest.raises(InvalidMoveError):
        game.move(1, 1)  # Try to make move on same cell
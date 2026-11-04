"""Automated tests for the Caro game main functionality and core logic."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime boots up correctly and achieves a canonical X win."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player X
    last_move: Final[Move] = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validation checks when game is ended."""
    game: Final[CaroGame] = run_demo()  # Creates a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame()
    
    # Move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame()
    
    # Make first move successfully
    game.move(7, 7)
    
    # Attempting to move on the same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical move sequence leading to horizontal X win on ninth move."""
    game: Final[CaroGame] = CaroGame()
    
    # Sequence of moves leading to horizontal win for X
    sequence: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X
        (8, 7),  # Move 2: O
        (7, 8),  # Move 3: X
        (8, 8),  # Move 4: O
        (7, 9),  # Move 5: X
        (8, 9),  # Move 6: O
        (7, 10), # Move 7: X
        (8, 10), # Move 8: O
        (7, 11)  # Move 9: X (winning move)
    ]
    
    # Play each move and check that no win occurs before the 9th move
    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        
        # Should not have won yet after 8 moves
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Should win after 9th move
            assert game.status() == Status.X_WON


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
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Board should be reset to size 15
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
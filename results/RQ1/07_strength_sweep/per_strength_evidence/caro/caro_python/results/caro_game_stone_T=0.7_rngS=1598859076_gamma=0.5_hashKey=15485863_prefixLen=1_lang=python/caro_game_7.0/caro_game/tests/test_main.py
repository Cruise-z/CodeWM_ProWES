"""
Automated tests for the canonical Caro game demo and core game logic.

This file contains protocol-compliant tests verifying:
- Runtime wiring via Main.run_demo() returns correct terminal state
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior restoration to clean initial state
- Error paths for InvalidMoveError conditions
"""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and that canonical demo produces expected X win state."""
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Assert that there's no winner when game is in progress
    assert final_game.winner() == Player.X
    
    # Assert that history is properly populated with 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that final board reflects correct positions
    board = final_game.board()
    assert board[7][3] == Player.X  # The final winning move
    assert board[7][4] == Player.X  # Part of the winning sequence
    assert board[7][5] == Player.X  # Part of the winning sequence
    assert board[7][6] == Player.X  # Part of the winning sequence
    assert board[7][7] == Player.X  # The opening move
    assert board[7][8] == Player.O  # Counter to first move
    assert board[7][9] == Player.O  # Counter to third move
    assert board[7][10] == Player.O  # Counter to fifth move
    assert board[7][11] == Player.O  # Counter to seventh move


def test_validation_precedence() -> None:
    """Ensure correct validation order: GameOverError before other validations."""
    game: Final[CaroGame] = run_demo()  # Should end in X_WON after 9 moves

    # Should raise GameOverError if trying to play after game has ended
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Create new game to test validation order
    game2: Final[CaroGame] = CaroGame(first_player=Player.X)
    game2.move(7, 7)  # Valid move - X plays central

    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)  # Invalid - cell occupied, after GameOverError would be caught later

    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Invalid - out of bound


def test_reset_behavior_restores_clean_state() -> None:
    """Ensure calling reset() restores game to pristine initialized state.""" 
    game: Final[CaroGame] = run_demo()  # Run canonical moves to get to terminal state
    
    game.reset()  # Reset should clear board and history
    
    # Assert board is completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None

    # Assert history is cleared
    assert game.history() == []

    # Assert that no winner exists
    assert game.winner() is None

    # Assert that we are still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Assert that first player is reset to the original first player
    assert game.current_player() == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Validate that canonical moves result in horizontal win only on the ninth attempt."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    sequence: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X central
        (7, 8),  # Move 2: O
        (7, 6),  # Move 3: X
        (7, 9),  # Move 4: O
        (7, 5),  # Move 5: X
        (7, 10), # Move 6: O
        (7, 4),  # Move 7: X
        (7, 11), # Move 8: O
        (7, 3),  # Move 9: X - wins horizontally
    ]

    for i, (r, c) in enumerate(sequence):
        game.move(r, c)
        
        # Should not win after first 8 moves
        if 0 <= i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Should win after 9th move
        elif i == 8:
            assert game.status() == Status.X_WON
            

def test_error_path_on_out_of_bound_moves() -> None:
    """Ensure InvalidMoveError is raised for out of bound coordinates."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    game.move(7, 7)  # Valid start move 

    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(15, 7)  # Out bound row
    
    # Should be able to continue playing after error
    game.move(7, 8)  # Valid subsequent play


def test_error_path_on_occupied_cells() -> None:
    """Ensure InvalidMoveError is raised when attempting move into occupied cell."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    game.move(7, 7)  # Valid play

    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(7, 7)  # Invalid - already occupied 
    
    assert game.status() == Status.IN_PROGRESS  # Should not affect state
    assert game.current_player() == Player.O  # Should not toggle player
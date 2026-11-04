"""Automated tests for the Caro game main runtime and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Run the demo and check the final state
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed at (7, 10) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_validation_precedenceGameOverError() -> None:
    """Verify GameOverError is raised before any other validations when game is over."""
    game = CaroGame()
    
    # Make moves to reach a win state (X wins)
    moves = [
        (7, 6), (7, 5),  # X, O
        (7, 7), (7, 4),  # X, O  
        (7, 8), (7, 3),  # X, O
        (7, 9), (7, 2),  # X, O
        (7, 10),         # X - win
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_bounds() -> None:
    """Verify InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Verify game starts IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Attempting to move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large


def test_validation_precedenceInvalidMoveError_occupied() -> None:
    """Verify InvalidMoveError for occupied cell on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Verify game starts IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Make first move at (0, 0) by X
    game.move(0, 0)
    assert game.current_player() == Player.O  # X's turn is over
    
    # Attempting to move at the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in a horizontal win only on the 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    # Check that game remains IN_PROGRESS after eight moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        if i < 7:  # After seven moves (before ninth), game should still be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Make final move that causes win
    game.move(7, 10)  # X wins
    
    # Verify win occurred on the 9th move and status reflects X_WIN
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Verify reset behavior clears board, history, and restores initial conditions."""
    # Run the demo to get a filled game
    final_game = run_demo()
    
    # Reset the game
    final_game.reset()
    
    # Check board is empty
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history is cleared
    assert len(final_game.history()) == 0
    
    # Check status is IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check winner is None
    assert final_game.winner() is None
    
    # Check current player is first player (X)
    assert final_game.current_player() == Player.X
    
    # Check that we can make moves again
    final_game.move(0, 0)
    assert final_game.current_player() == Player.O
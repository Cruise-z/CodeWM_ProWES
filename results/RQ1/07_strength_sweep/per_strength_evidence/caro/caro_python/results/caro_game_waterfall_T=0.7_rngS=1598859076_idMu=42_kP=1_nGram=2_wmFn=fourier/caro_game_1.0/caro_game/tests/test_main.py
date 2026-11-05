"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Verify the board reflects the final state
    board = final_game.board()
    expected_positions = [(7, 1), (7, 2), (7, 3), (7, 4), (7, 5)]
    for row, col in expected_positions:
        assert board[row][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - wins
    
    # Try to make another move after game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to occupy same spot


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one to check status progression
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 2
        (7, 4),  # X move 3
        (7, 7),  # O move 4
        (7, 3),  # X move 5
        (7, 8),  # O move 6
        (7, 2),  # X move 7
        (7, 9),  # O move 8
        (7, 1),  # X move 9 - completes horizontal line of 5
    ]
    
    # Check statuses before final move
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        if i < 7:  # After 7 moves, game should still be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Final move should result in win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    
    # Verify win occurred at the correct position
    assert game.winner() == Player.X
    
    # Verify history contains all moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Should be O's turn now
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
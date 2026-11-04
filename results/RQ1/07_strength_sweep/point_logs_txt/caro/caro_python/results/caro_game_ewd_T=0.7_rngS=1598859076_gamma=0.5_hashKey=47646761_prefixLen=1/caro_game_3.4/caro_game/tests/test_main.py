"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the final move was made by Player.X at (7, 1)
    assert history[-1] == Move(7, 1, Player.X)
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    assert board[7][5] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves_to_win = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Verify GameOverError is raised for any subsequent move attempt
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row is negative
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column exceeds board size
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same cell, now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move horizontal win occurs on the ninth move."""
    game = CaroGame()
    
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1) - completes the five-in-a-row for X
    ]
    
    # Verify that no win occurs before the ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Verify win occurs on the ninth move
    game.move(7, 1)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves
    moves = [
        (0, 0),
        (0, 1),
        (1, 0),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved and is in progress
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset results in clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    
    # Verify the board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify that another move is valid after reset
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][10] == Player.X  # Last move by X
    assert board[7][9] == Player.X   # Fifth consecutive X
    assert board[7][8] == Player.X   # Fourth consecutive X
    assert board[7][7] == Player.X   # Third consecutive X
    assert board[7][6] == Player.X   # Second consecutive X
    assert board[7][5] == Player.O   # O placed second
    assert board[7][4] == Player.O   # O placed fourth
    assert board[7][3] == Player.O   # O placed sixth
    assert board[7][2] == Player.O   # O placed eighth


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10)  # X - wins
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Even if the position is valid, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row too small
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column too small
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    # Start fresh game
    game = CaroGame()
    
    # Execute the exact sequence from the canonical moves
    moves = [
        (7, 6),  # X first
        (7, 5),  # O second
        (7, 7),  # X third
        (7, 4),  # O fourth
        (7, 8),  # X fifth
        (7, 3),  # O sixth
        (7, 9),  # X seventh
        (7, 2),  # O eighth
        (7, 10), # X ninth - wins
    ]
    
    # Execute each move step by step
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify game is still in progress before the ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # Verify the board reflects the current move
        board = game.board()
        assert board[row][col] == (Player.X if i % 2 == 0 else Player.O)
    
    # After all moves, game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Perform some moves to change the state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make new moves after reset
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[7][7] == Player.X
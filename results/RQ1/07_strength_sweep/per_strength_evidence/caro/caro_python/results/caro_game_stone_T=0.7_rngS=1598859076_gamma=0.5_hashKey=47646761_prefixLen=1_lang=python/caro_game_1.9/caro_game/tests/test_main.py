"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10) # O
    game.move(7, 11) # X
    game.move(7, 12) # O
    game.move(7, 13) # X - Win for X
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Attempt to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Make a move
    game.move(7, 7)
    
    # Try to make another move at the same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes horizontal line of 5 X's
    ]
    
    # Execute each move and verify no win until the 9th move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # After 9 moves, X should have won
        else:
            assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 5)
    game.move(7, 6)
    
    # Verify the board isn't empty and game has started
    assert not game.board()[7][5] is None
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify the board is now empty
    for row in game.board():
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the current player is back to the first player (X)
    assert game.current_player() == Player.X
    
    # Verify the winner is None
    assert game.winner() is None
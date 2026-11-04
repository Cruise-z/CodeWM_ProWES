"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final configuration
    board_state = game.board()
    
    # Check that the winning line is correctly placed
    # Horizontal win at row 7, columns 0-4
    for col in range(5):
        assert board_state[7][col] == Player.X
    for col in range(5, 15):
        assert board_state[7][col] is None
    
    # Check that the opponent's pieces are placed appropriately
    for col in range(4):
        assert board_state[8][col] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This should end in X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to test validation precedence on IN_PROGRESS games
    game.reset()
    
    # Attempt to make an out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Another out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Move at occupied cell should raise InvalidMoveError
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal X win on the ninth move."""
    game = CaroGame()
    
    # Move sequence that should result in a horizontal win for X
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - Should win here
    ]
    
    # Execute moves one by one and verify state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before the 9th move, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            # Verify moves are recorded properly
            assert len(game.history()) == i + 1
            # Last move should be consistent with our expectation
            assert game.history()[-1].row == row
            assert game.history()[-1].col == col
        else:
            # On the 9th move, game should end in X_WON
            assert game.status() == Status.X_WON
            # Winner should be set to Player X
            assert game.winner() == Player.X
            # History should contain all 9 moves
            assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    # Start a fresh game and perform some moves
    game = CaroGame()
    
    # Make several moves
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X goes first, so it's O's turn now
    
    # Reset the game
    game.reset()
    
    # After reset, state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Reset should restore first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
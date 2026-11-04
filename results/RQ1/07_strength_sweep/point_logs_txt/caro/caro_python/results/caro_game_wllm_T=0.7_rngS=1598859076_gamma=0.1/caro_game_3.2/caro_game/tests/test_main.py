"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final move
    board_state = final_game.board()
    assert board_state[7][7] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(7, 3)  # X
    game.move(8, 3)  # O
    game.move(7, 4)  # X
    game.move(8, 4)  # O
    game.move(7, 5)  # X
    game.move(8, 5)  # O
    game.move(7, 6)  # X
    game.move(8, 6)  # O
    game.move(7, 7)  # X - This should win for X
    
    # At this point, game should be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column for 15x15 board
    
    # Test occupied cell move
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that leads to horizontal win for X
    moves = [
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X
        (8, 4),  # O
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X - Should win here
    ]
    
    # Execute moves one by one to track the game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that no wins occur before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
    
    # After 9 moves, X should win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that board reflects win
    board_state = game.board()
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 3)  # X
    game.move(8, 3)  # O
    game.move(7, 4)  # X
    game.move(8, 4)  # O
    
    # Verify game state is not initial
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make a new move after reset
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7
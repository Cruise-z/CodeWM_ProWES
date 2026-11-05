"""Automated tests for the Caro game implementation, validating runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Setup: run demo to reach a won state
    game = run_demo()
    
    # Verify that attempting to move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify that the game state didn't change due to the raised exception
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact scenario described: horizontal win on the ninth move."""
    game = CaroGame()
    
    # Make six moves that don't result in a win
    moves = [
        (7, 0),  # X
        (6, 0),  # O  
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win yet, still in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X's turn
    assert len(game.history()) == 6
    
    # Make move 7, still no win
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn
    assert len(game.history()) == 7
    
    # Make move 8, still no win
    game.move(6, 3)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X's turn
    assert len(game.history()) == 8
    
    # Make move 9, should result in win
    game.move(7, 4)  # X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the win moves were recorded correctly
    expected_history = [
        Move(7, 0, Player.X),
        Move(6, 0, Player.O),
        Move(7, 1, Player.X),
        Move(6, 1, Player.O),
        Move(7, 2, Player.X),
        Move(6, 2, Player.O),
        Move(7, 3, Player.X),
        Move(6, 3, Player.O),
        Move(7, 4, Player.X)
    ]
    
    assert game.history() == expected_history


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Play through some moves and create a non-initial state
    game = CaroGame()
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify game properties return to initial states
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the game is ready to accept new moves
    game.move(0, 0)  # Should succeed now
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
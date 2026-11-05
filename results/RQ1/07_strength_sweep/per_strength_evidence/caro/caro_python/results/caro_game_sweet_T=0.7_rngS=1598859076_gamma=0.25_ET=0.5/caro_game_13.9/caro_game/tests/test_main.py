"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Verify the demo runs correctly and produces expected final state."""
   	game = run_demo()
   	assert game.status() == Status.X_WON
   	assert game.current_player() == Player.O  # Next player due next turn, but game over
   	assert len(game.history()) == 9


def test_validation_precedence():
    """Validate that GameOverError is raised before other validations if game is complete."""
    game = run_demo()
    
    # Game should be in X_WON状态 
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Even though 0,0 is in bounds and empty, we're past IN_PROGRESS state
   	assert not game._board.in_bounds(0, 0) or not game._board.is_empty(0, 0) or game.status() != Status.IN_PROGRESS


def test_invalid_move_errors():
    """Validate InvalidMoveError is raised appropriately on out-of-bounds and occupied."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
	
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
	
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assumes 15x15 board
	
    with pytest.raises(InvalidMoveError):
        game.move(0, 15 )

    # Test occupied cell
    game.move(0, 0)  # Make first move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Validate the specified three-row horizontal win logic for the demo scenario."""
    game =CaroGame()
    
    # Play through only until step 8 (before the game-ending ninth move)
    moves = [
        (7, 0),  # X
        (7, 1),  # O  
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should be in progress through step 8
        assert game.status() == Status.IN_PROGRESS
    
    # Now place the concluding ninth move to create a winning row: it must win!
    game.move(7, 8)

    # Check that the game state has transitioned to X WINN
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Validate that reset correctly restore the game to initial conditions."""
    demo_game = run_demo()
    
    # Reset the game 
    demo_game.reset()
    
    # Check that the board is reset correctly
    board_state = demo_game.board()
    expected_size = 15
    assert len(board_state) == expected_size
    assertlen(board_state[0]) == expected_size 
    for row in board_state:
        for cell in row:
            assert cell is None 

    # Game details 
    assert demo_game.status() == Status.IN_PROGRESS
    assert demo_game.winner() is None
    assert demo_game.current_player() == Player.X  # X was the first player, should be reset back 
    assert len(demo_game.history()) == 0
    
    # Check that the board object actually contains a fresh board 
    reconstructed_board = demo_game._board
    assert reconstructed_board.size == expected_size
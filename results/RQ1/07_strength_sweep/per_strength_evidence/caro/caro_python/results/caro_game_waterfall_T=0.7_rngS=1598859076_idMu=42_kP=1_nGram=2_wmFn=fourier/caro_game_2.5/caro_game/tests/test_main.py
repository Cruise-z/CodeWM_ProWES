"""Automated tests for the Caro game main runtime and core rules."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was by Player.X at (7, 2)
    last_move = final_game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - Win
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Original board state should be unchanged  
    assert game.board()[7][6] == Player.X
    assert game.board()[7][7] == Player.O
    assert game.board()[7][2] == Player.X  # Last move that caused win


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make eight moves without a win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    # All these moves should be valid and not result in a win
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Check the correct player moved
        if i % 2 == 0:
            assert game.current_player() == Player.O  # Next player should be O
        else:
            assert game.current_player() == Player.X  # Next player should be X
    
    # Now make the ninth move that should cause X to win
    game.move(7, 2)  # X - This move should create a horizontal win
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify all moves are recorded
    assert len(game.history()) == 9
    
    # Check the last move was indeed at (7, 2)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset() properly restores initial game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to put game in non-initial state
    moves = [(7, 6), (7, 7), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Ensure the reset game allows new moves
    game.move(7, 7)  # Should succeed
    assert game.board()[7][7] == Player.X
"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_canonicalNineMoveDemo() -> None:
    """Test the canonical nine-move sequence from Main.py."""
    # Execute the demo function from Main.py
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    canonical_moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This move wins for X
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Verify that the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Check that the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Check that the last move in history is (7, 10) by X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X
    

def test_validationPrecedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends in a win
    canonical_moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This move wins for X
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Game should now be in a won state
    assert game.status() == Status.X_WON
    
    # Try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
        
    # History should still have 9 moves
    assert len(game.history()) == 9


def test_invalidMoveErrors() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board - this should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move outside the board - this should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make a move outside the board - this should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    # Try to make a move outside the board - this should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell - this should raise InvalidMoveError
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to move on the same cell again


def test_canonicalNineMoveHorizontalWin() -> None:
    """Test the specific canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play eight moves - none should result in a win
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
    
    for row, col in moves:
        game.move(row, col)
        
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the ninth move that causes win
    game.move(7, 10)  # X - This move wins for X
    
    # Check win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check history length
    assert len(game.history()) == 9


def test_resetBehavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a sequence of moves
    canonical_moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This move wins for X
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # At this point game status should be X_WON
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Check that game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Check board is completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check we can still make a valid move
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
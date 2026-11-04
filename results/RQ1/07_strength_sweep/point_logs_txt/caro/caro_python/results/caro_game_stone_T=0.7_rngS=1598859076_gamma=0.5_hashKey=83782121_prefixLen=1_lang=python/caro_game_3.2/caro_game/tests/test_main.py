"""Test cases for the Caro game main runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player X
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame()
    
    # Play the canonical sequence to get a win
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 2)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X - wins
    
    # Verify game is now over
    assert game.status() != Status.IN_PROGRESS
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_moves_during_progress() -> None:
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an already occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Occupied cell
    
    # Verify game state remains consistent
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence produces a horizontal win on the ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Play moves 1-8 without win
    game.move(7, 0)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player
    
    game.move(7, 5)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player
    
    game.move(7, 1)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player
    
    game.move(7, 6)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player
    
    game.move(7, 2)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player
    
    game.move(7, 7)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player
    
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player
    
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player
    
    # Now make the winning move (move 9)
    game.move(7, 4)  # X - completes 5-in-a-row horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify history contains correct moves
    history = game.history()
    assert history[0].row == 7 and history[0].col == 0 and history[0].player == Player.X
    assert history[1].row == 7 and history[1].col == 5 and history[1].player == Player.O
    assert history[2].row == 7 and history[2].col == 1 and history[2].player == Player.X
    assert history[3].row == 7 and history[3].col == 6 and history[3].player == Player.O
    assert history[4].row == 7 and history[4].col == 2 and history[4].player == Player.X
    assert history[5].row == 7 and history[5].col == 7 and history[5].player == Player.O
    assert history[6].row == 7 and history[6].col == 3 and history[6].player == Player.X
    assert history[7].row == 7 and history[7].col == 8 and history[7].player == Player.O
    assert history[8].row == 7 and history[8].col == 4 and history[8].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    # Start with a game and play some moves
    game = CaroGame()
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.board()[7][0] == Player.X
    assert game.board()[7][5] == Player.O
    assert game.board()[7][1] == Player.X
    
    # Reset
    game.reset()
    
    # Verify game is now in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board()[7][0] is None
    assert game.board()[7][5] is None
    assert game.board()[7][1] is None
    
    # Verify new move works
    game.move(0, 0)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X
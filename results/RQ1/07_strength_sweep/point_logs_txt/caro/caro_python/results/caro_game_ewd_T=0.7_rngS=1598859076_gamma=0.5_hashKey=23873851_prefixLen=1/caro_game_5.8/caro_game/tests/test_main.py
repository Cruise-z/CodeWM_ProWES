"""Automated tests verifying the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 7) which causes X win
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 7
    assert last_move.player == Player.X
    

def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation on completed games."""
    game = run_demo()
    
    # Try to make another move after game completion (should fail fast)
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to move out-of-bounds when already over (still GameOverError priority)
    with pytest.raises(GameOverError):
        game.move(-1, -1)
        
    # Try to move into an occupied cell when already over (still GameOverError priority)
    with pytest.raises(GameOverError):
        game.move(7, 7)


def test_invalid_moves_during_progress() -> None:
    """Test proper InvalidMoveError raises during IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds 
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Try to move to occupied cell
    game.move(7, 7)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # This should fail as cell is already occupied
 

def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win occurs precisely on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should remain in progress
    winning_sequence = [(7, 0), (7, 2), (7, 1), (7, 4), (7, 3), 
                        (7, 6), (7, 5), (7, 8)]  # 8 moves
    
    for row, col in winning_sequence:
        game.move(row, col)
        # Verify we're still in progress after every move
        assert game.status() == Status.IN_PROGRESS

    # Play 9th and final move that causes X win
    game.move(7, 7)  
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test reset restores the board to pristine initial state."""
    # Start with a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some canonical moves
    winning_sequence = [(7, 0), (7, 2), (7, 1)]
    for row, col in winning_sequence:
        game.move(row, col)
    
    # Verify we're in progress, history is built
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Call reset
    game.reset()
    
    # Verify it's back to default initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is cleared
    board_snapshot = game.board() 
    assert board_snapshot[7][0] is None
    assert board_snapshot[7][2] is None
    assert board_snapshot[7][1] is None
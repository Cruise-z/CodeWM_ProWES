""" Automated tests for the Caro game demonstrating runtime wiring and core behavior.

These tests cover:
- Basic runtime wiring through Main.py
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior restoration to initial clean state
- Error handling for InvalidMoveError conditions

Tests are deterministic, headless and rely only on imported packages.
"""

import pytest
from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from caro.game import CaroGame as CaroGameImpl
from caro.board import Board
from caro.move import Move
from caro.types import Player as PlayerEnum
from caro.types import Status as StatusEnum
from caro.errors import InvalidMoveError as InvalidMoveErrorClass
from caro.errors import GameOverError as GameOverErrorClass
from caro.rules import has_five_or_more
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test runtime wiring and canonical nine-move horizontal X win."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    
    # Ensure the final game reflects exactly nine moves with correct player turns
    history = final_game.history()
    assert len(history) == 9
    assert history[0].player == Player.X
    assert history[1].player == Player.O  
    assert history[8].player == Player.X
    
    expected_positions = [
        (7, 3),  # Move 1
        (8, 3),  # Move 2
        (7, 4),  # Move 3
        (8, 4),  # Move 4
        (7, 5),  # Move 5
        (8, 5),  # Move 6
        (7, 6),  # Move 7
        (8, 6),  # Move 8
        (7, 7)   # Move 9 - causes win for X
    ]
   
    assert [(move.row, move.col) for move in history] == expected_positions
    
    assert final_game.current_player() == Player.O


def test_validation_precedence():
    """Test move validations follow strict order: GameOverError before others.""" 
    
    game = CaroGameImpl()
    
    # First move: should succeed  
    game.move(7, 3) 
    
    # Second move: should succeed  
    game.move(8, 3)  
    
    # Third: should succeed  
    game.move(7, 4)  
    
    # On ninth turn, we expect a win and end game  
    game.move(7, 7)
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - this must raise GameOverError before 
    # any other validation since the game status changed
    with pytest.raises(GameOverErrorClass):
        game.move(7, 6)

    with pytest.raises(GameOverErrorClass):
        game.move(7, 0)


def test_invalid_move_bounds_error_during_inprogress():
    """Test out-of-bound moves cause InvalidMoveError during IN_PROGRESS games."""

    game = CaroGameImpl()
    
    with pytest.raises(InvalidMoveErrorClass):
        game.move(-1, 0)  # Out-of-bound row 

    with pytest.raises(InvalidMoveErrorClass):
        game.move(15, 0)  # Out-of-bound row 

    with pytest.raises(InvalidMoveErrorClass):
        game.move(7, -1)  # Out-of-bound col

    with pytest.raises(InvalidMoveErrorClass):
        game.move(7, 15)  # Out-of-bound col

def test_invalid_move_occupied_cell_error_during_inprogress():
    """Test occupied cell causes InvalidMoveError during IN_PROGRESS games."""

    game = CaroGameImpl()
    
    game.move(7, 3)  # Player x plays
    
    with pytest.raises(InvalidMoveErrorClass):
        game.move(7, 3)  # Try to occupy same cell -- invalid


def test_canonical_win_detection_at_nine():
    """Test win detection works specifically at ninth turn."""
    game = CaroGameImpl()
    
    def play_sequence():
        moves = [
            (7, 3),  # player x - 0
            (8, 3),  # player o - 1  
            (7, 4),  # player x - 2
            (8, 4),  # player o - 3
            (7, 5),  # player x - 4
            (8, 5),  # player o - 5
            (7, 6),  # player x - 6
            (8, 6),  # player o - 7
        ] 
        
        for pos in moves:
            row, col = pos 
            game.move(row, col)
        
        return len(game.history())
    
    num_moves_before_nine = play_sequence()
    assert num_moves_before_nine == 8
    
    assert game.status() == Status.IN_PROGRESS  # Should not end at 8
          
    game.move(7, 7)  # Ninth and winning move 
    assert num_moves_before_nine == 8
    assert len(game.history()) == 9     
    
    assert game.status() == Status.X_WON
    
    assert game.current_player() == Player.O


def test_reset_behavior():
    """Test the reset functionality restores clean initial game configuration.""" 
    
    original_board_size = 15
    first_play_order = Player.O 
    
    game = CaroGameImpl(size=original_board_size, first_player=first_play_order)

    game.move(7, 3)  # Play a couple 
    game.move(8, 3)  
    
    history_before = list(game.history())
    status_before = game.status()  
    current_player_before = game.current_player()
    was_won_or_draw_before = status_before != Status.IN_PROGRESS
          
    game.reset()
    
    assert len(game.history()) == 0
    assert len(history_before) != 0 
    
    assert game.status() == Status.IN_PROGRESS
          
    assert game.current_player() == first_play_order
    
    assert game.winner() is None
    
    matrix = game.board()
    assert len(matrix) == original_board_size
    assert len(matrix[0]) == original_board_size
          
    assert all(all cell is None for row in matrix for cell in row) 

    assert history_before != game.history()


def test_rules_function_isolated():
    """Test the rules function works in isolation."""
    myboard = Board(15) 
    
    player_x = PlayerEnum.X  

    myboard.set_cell(7, 3, player_x)
    myboard.set_cell(7, 4, player_x)
    myboard.set_cell(7, 5, player_x)
    myboard.set_cell(7, 6, player_x)
    myboard.set_cell(7, 7, player_x)
        
    assert has_five_or_more(myboard, 7, 3, player_x)
    assert has_five_or_more(myboard, 7, 4, player_x)
    assert has_five_or_more(myboard, 7, 6, player_x)
    assert has_five_or_more(myboard, 7, 7, player_x)
    assert has_five_or_more(myboard, 7, 0, player_x)  # Still counts the five at 3-7
    
    assert myboard.at(7, 3) != player_x  # Should not modify the underlying board
         

def test_move_history_immutable_semantics():
    """Test the history returns a safe view of moves."""
    game = CaroGameImpl()
    
    game.move(7, 3)  # Player x plays 
    game.move(8, 3)  # Player o plays
    
    history = game.history()

    assert len(history) >=2
          
    history.append(Move(-1, -1, PlayerEnum.X)) # This shouldn’t mutate real history
    
    assert len(game.history()) ==2  # Real state unchanged
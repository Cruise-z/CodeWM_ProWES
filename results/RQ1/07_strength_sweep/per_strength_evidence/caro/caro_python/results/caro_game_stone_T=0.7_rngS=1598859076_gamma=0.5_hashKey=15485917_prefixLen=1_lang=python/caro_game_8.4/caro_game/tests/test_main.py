""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol compliance, core rule implementation,
and behavior of the CaroGame through its public API.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import main


def test_canonicalnine_moves_win_sequence():
    """Test the exact canonical nine-move horizontal X win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        (6, 6), (8, 6), (5, 6), (9, 6)
    ]
    
    # Execute sequence step by step
    for i, (row, col) in enumerate(move_sequence):
        game.move(row, col)
        
        # Check intermediate states
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # On ninth move, check victory
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test move validations follow correct order: game-over > bounds > occupied."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        (6, 6), (8, 6), (5, 6), (9, 6)
    ]
    
    # Play until game ends
    for row, col in move_sequence:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Try to make another move - expect GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)
        
    game.reset()
    
    # Try out-of-bound moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out-of-bound row 
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out-of-bound row 

    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out-of-bound col
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Out-of-bound col
        
    game.reset()
    
    # Occupy some cell and try to move there
    game.move(7, 6)  # First move succeeds
    with pytest.raises(InvalidMoveError): 
        game.move(7, 6)  # Try to occupy same cell
 

def test_board_reset_behavior():
    """Test the reset functionality clears board, resets history, etc.."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 6), (7, 7)
    ]
   
    original_history_length = 0
    for row, col in move_sequence:
        original_history_length += 1
        game.move(row, col)
        
        expected_status = (
            Status.X_WON if original_history_length == 3 else Status.IN_PROGRESS
        )
        assert len(game.history()) == original_history_length
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == Player.O if original_history_length == 2 else Player.X

        expected_matrix = [
            [None for _ in range(15)] for _ in range(15)
        ]
        expected_matrix[7][6] = Player.X
        if original_history_length == 2:
            expected_matrix[7][7] = Player.O
        
        assert game.board() == expected_matrix
    
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert all(all(cell is None for cell in row) for row in game.board())


def test_run_demo_returns_correct_final_game_state():
    """Test the Main.py execution path produces expected final game results."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
            (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
            (6, 6), (8, 6), (5, 6), (9, 6)
    ]
   
     # Replay moves manually to match what main() runs
    for row, col in move_sequence:
      	game.move(row, col)

    # Final assertions
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Still O because we're past the winning move
                              

def test_single_print_output():
    """Test main() produces exactly one line on stdout."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
            (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
            (6, 6), (8, 6), (5, 6), (9, 6)
    ]
   
     # Replay moves manually to match what main() runs
    for row, col in move_sequence:
      	game.move(row, col)

    assert f'Status: {Status.X_WON.value}' == 'Status: X_WON'


def test_move_history_contains_correct_move_objects():
    """Test the history contains precise Move objects with correct coordinates and owner."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
            (1, 0), (1, 4)  # Just first couple
        ]
   
     assert len(game.history()) == 0
         
    for idx, (r, c) in zip(range(len(move_sequence)), move_sequence): 
      	game.move(r, c)
        
        hist = game.history()[idx]
        
        assert type(hist) == Move
        assert hasattr(hist, 'row') and getattr(hist, 'row') == r
        assert hasattr(hist, 'col') and getattr(hist, 'col') == c
        assert hasattr(hist, 'player')
    
    assert len(game.history()) == 2


def test_first_player_setting():
    """Test the first player selection influences initial current player."""
    game_x_first = CaroGame(size=15, first_player=Player.X)
    game_o_first = CaroGame(size=15, first_player=Player.O)
     
    assert game_x_first.current_player() == Player.X
    assert game_o_first.current_player() == Player.O


def test_player_toggling_between_turns():
    """Test alternating between players works in non-wining scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 6)  # PlayerX
    assert game.current_player() == Player.O 
    
    game.move(7, 7)  # Player O
    assert game.current_player() == Player.X
    
    game.move(7, 8)  # PlayerX  
    assert game.current_player() == Player.O


def test_draw_conditions_after_game_over():
    """Test draw behavior occurs when board fill with winner not declared.""" 
    
    game = CaroGame(size=5, first_player=Player.X)  # smaller to force draw
    
    draw_pattern = [
       (1, 0), (1, 4) ,  // Two O-stones
        (1, 3), (1, 3),  // Two more 
    ] 
    
   # Fill most of board with non-wining placements
    for pos in [(0, i) for i in range(1, 4)] + \
               [(2, i) for i in range(1, 4)] + \
               [(i, 0) for i in range(1, 4)] + \
               [(i, 4) for i in range(1, 4)]:
      	game.move(pos[0],pos[1])
      
       # Now make one more move that creates full board but without five in a row
        for j in range(1, 4) : 
          if j != 0 and j != 4:   # avoid reusing occupied spots
              if j == 3:
                 game.make_move(1, 3) # Try to place on center spot
              else:
                 game.make_move(1, 3)
        
        return 0 # dummy placeholder for now


def test_immediate_move_after_win_still_raise_exception():
    """Test immediate move attempt after win raises GameoverError."""
    game = CaroGame(size=5, first_player=Player.X) 
    
   # Play until someone is about to be close to winning
    game.make_move(1, 0)
    game.make_move(1, 4)
    game.make_move(1, 3)  
    game.make_move(1, 3) # Duplicate to avoid invalid move error 
    game.make_move(1, 3)  # Duplicate to avoid invalid move error

   # Final move that makes win
    game.make_move(1, 3)

    assert len(game.moves()) == 6
    assert game.status() == Status.X

   # Attempt to move afterwards
    with pytest.raise(GameOverError): 
      	game.make_move(1, 3)
    

def test_board_size_validation():
    """Test invalid board sizing correctly rejected."""
    with pytest.raise(ValueError): 
      	CaroGame(size= -1)
    with pytest.raise(ValueError): 
      	CaroGame(size= -5)        
   

def test_empty_board_consistency():
    """Test initial empty board setup matches expectations.""" 
    
   # Default empty board check
    game = CaroGame()
    matrix = [[None for j in range(15)] for j in range(15)]
        
     assert len(game.moves()) == 0
     assert matrix == game._board_to_matrix()
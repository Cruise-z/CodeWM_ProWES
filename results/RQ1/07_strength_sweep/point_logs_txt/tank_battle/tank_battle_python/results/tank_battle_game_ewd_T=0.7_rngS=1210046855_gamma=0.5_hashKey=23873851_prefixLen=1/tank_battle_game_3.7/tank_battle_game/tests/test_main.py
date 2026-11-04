"""Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
"""

import sys
from unittest.mock import patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert isinstance(game, Game)
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move properly."""
    tank = Tank()
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move()
    
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire properly."""
    tank = Tank()
    assert tank._is_firing is False
    
    result = tank.fire()
    assert result is True
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile can move properly."""
    projectile = Projectile()
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move()
    
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 2.0


def test_projectile_interaction():
    """Test that the Projectile can interact properly."""
    projectile = Projectile()
    projectile._is_active = True
    
    result = projectile.interact()
    assert result is True
    assert projectile._is_active is False


def test_collision_detection():
    """Test that the Collision can detect properly."""
    collision = Collision()
    result = collision.detect()
    assert result is None


def test_state_update():
    """Test that the State can update properly."""
    state = State()
    initial_score = state._score
    initial_level = state._level
    
    # Test updating with a known event
    state.update("hit_target")
    assert state._score == initial_score + 10
    assert state._level == initial_level
    
    # Test updating with another known event
    state.update("level_complete")
    assert state._score == initial_score + 10  # Should remain unchanged
    assert state._level == initial_level + 1
    
    # Test updating with an unknown event
    state.update("unknown_event")
    assert state._score == initial_score + 10  # Should remain unchanged
    assert state._level == initial_level + 1   # Should remain unchanged


def test_game_run():
    """Test that the Game can run properly."""
    game = Game()
    
    # Mock the methods to avoid actual execution
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_proj_move, \
         patch.object(game._projectile, 'interact') as mock_proj_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Call the run method
        result = game.run()
        
        # Verify the results
        assert result == "success"
        
        # Verify all the expected calls were made
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_proj_move.assert_called_once()
        mock_proj_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_main_function():
    """Test the main function's behavior with successful game execution."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup the mock to return a successful game instance
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run.return_value = "success"
        
        # Import main function after mocking
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify result
        assert result == "success"
        
        # Verify the Game was instantiated and run
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()


def test_main_function_error_handling():
    """Test the main function's error handling."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup the mock to raise an exception
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import main function after mocking
        from Main import main
        
        # Capture stderr output
        with patch('sys.stderr') as mock_stderr:
            # Call main function
            result = main()
            
            # Verify result
            assert result == "error"
            
            # Verify the Game was instantiated but raised exception
            mock_game_class.assert_called_once()
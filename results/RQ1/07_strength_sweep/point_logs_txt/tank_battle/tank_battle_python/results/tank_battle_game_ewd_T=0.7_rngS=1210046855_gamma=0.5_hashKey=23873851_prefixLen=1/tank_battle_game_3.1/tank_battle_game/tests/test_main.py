"""Protocol test for the tank battle game.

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
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_initialization():
    """Test that the Tank object initializes correctly."""
    tank = Tank()
    
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.health == 100


def test_projectile_initialization():
    """Test that the Projectile object initializes correctly."""
    projectile = Projectile()
    
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.active is False


def test_collision_initialization():
    """Test that the Collision object initializes correctly."""
    collision = Collision()
    
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State object initializes correctly."""
    state = State()
    
    assert state.get_current_state() == "idle"
    assert state.is_game_over() is False


def test_game_run():
    """Test that the Game.run method executes without errors."""
    game = Game()
    
    # Mock the methods to avoid actual printing
    with patch.object(game.tank, 'move'), \
         patch.object(game.tank, 'fire'), \
         patch.object(game.projectile, 'move'), \
         patch.object(game.projectile, 'interact'), \
         patch.object(game.collision, 'detect'), \
         patch.object(game.state, 'is_game_over', return_value=True):
        
        result = game.run()
        
        assert result == "success"


def test_main_function():
    """Test the main function executes correctly."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run.return_value = "success"
        
        # Import main after mocking to ensure the mock is active
        from Main import main
        
        result = main()
        
        assert result == "success"
        mock_game_class.assert_called_once()


def test_main_function_error_handling():
    """Test that main function handles exceptions correctly."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import main after mocking to ensure the mock is active
        from Main import main
        
        # Capture stdout to verify error message
        with patch('sys.stdout') as mock_stdout:
            result = main()
            
            assert result == "error"
            # Verify that error message was printed
            mock_stdout.write.assert_called()


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection returns expected value."""
    collision = Collision()
    
    # Test the detect method returns a boolean
    result = collision.detect()
    
    assert isinstance(result, bool)


def test_core_rule_state_management():
    """Test a small core rule: state management works correctly."""
    state = State()
    
    # Test initial state
    assert state.get_current_state() == "idle"
    assert state.is_game_over() is False
    
    # Test updating state
    state.update("running")
    assert state.get_current_state() == "running"
    
    # Test game over condition
    state.update("game_over")
    assert state.is_game_over() is True
    assert state.get_current_state() == "game_over"
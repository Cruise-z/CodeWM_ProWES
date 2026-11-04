"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch

# Import the modules that should be tested
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Mock the methods to avoid side effects during testing
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Run the game
        game.run()
        
        # Verify that all expected methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_core_rule_basic_functionality():
    """Test one small core rule: tank movement and firing."""
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Test movement
    with patch('builtins.print') as mock_print:
        tank.move(distance=5.0)
        mock_print.assert_called_with("Tank moved forward by 5.0 units")
    
    # Test firing
    with patch('builtins.print') as mock_print:
        result = tank.fire()
        mock_print.assert_called_with("Tank fired a projectile")
        assert result == "Projectile fired"
    
    # Create a projectile instance
    projectile = Projectile(x=15.0, y=25.0, velocity_x=2.0, velocity_y=3.0)
    
    # Test projectile movement
    with patch('builtins.print') as mock_print:
        projectile.move(time_step=2.0)
        mock_print.assert_called_with("Projectile moved to (19.0, 31.0)")
    
    # Test projectile interaction
    with patch('builtins.print') as mock_print:
        result = projectile.interact()
        mock_print.assert_called_with("Projectile interacted with environment")
        assert result == "Interaction completed"
    
    # Test collision detection
    collision = Collision()
    with patch('builtins.print') as mock_print:
        result = collision.detect()
        mock_print.assert_called_with("Collision detection performed")
        assert result == "Collision detected"
    
    # Test state updates
    state = State()
    with patch('builtins.print') as mock_print:
        result = state.update()
        mock_print.assert_called_with("Game state updated. Round: 2, Score: 0")
        assert result == "State updated"
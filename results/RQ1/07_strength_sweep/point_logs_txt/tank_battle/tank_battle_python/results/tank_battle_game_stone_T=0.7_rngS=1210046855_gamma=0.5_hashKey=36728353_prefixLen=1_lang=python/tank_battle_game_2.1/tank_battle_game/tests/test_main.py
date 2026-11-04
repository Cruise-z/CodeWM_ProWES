"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that should be included in the test
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Mock the methods to avoid actual execution
    with patch.object(game._tank, 'move') as mock_tank_move:
        with patch.object(game._tank, 'fire') as mock_tank_fire:
            with patch.object(game._projectile, 'move') as mock_projectile_move:
                with patch.object(game._projectile, 'interact') as mock_projectile_interact:
                    with patch.object(game._collision, 'detect') as mock_collision_detect:
                        with patch.object(game._state, 'update') as mock_state_update:
                            
                            # Call the run method
                            game.run()
                            
                            # Verify that all expected methods were called
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_projectile_move.assert_called_once()
                            mock_projectile_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called_once()


def test_core_rule_basic_functionality():
    """
    Test one small core rule: tank movement and firing.
    
    This tests the fundamental behavior of the tank entity.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Verify initial state
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0
    
    # Test movement
    with patch('builtins.print') as mock_print:
        tank.move(distance=5.0)
        mock_print.assert_called_with("Tank moved forward by 5.0 units")
    
    # Test firing
    with patch('builtins.print') as mock_print:
        result = tank.fire()
        mock_print.assert_called_with("Tank fired a projectile")
        assert result == "Projectile fired"


def test_projectile_functionality():
    """
    Test projectile movement and interaction.
    
    This tests the fundamental behavior of the projectile entity.
    """
    # Create a projectile instance
    projectile = Projectile(x=0.0, y=0.0, velocity_x=1.0, velocity_y=1.0)
    
    # Verify initial state
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._velocity_x == 1.0
    assert projectile._velocity_y == 1.0
    
    # Test movement
    with patch('builtins.print') as mock_print:
        projectile.move(time_step=2.0)
        mock_print.assert_called_with("Projectile moved to (2.0, 2.0)")
        assert projectile._x == 2.0
        assert projectile._y == 2.0
    
    # Test interaction
    with patch('builtins.print') as mock_print:
        result = projectile.interact()
        mock_print.assert_called_with("Projectile interacted with environment")
        assert result == "Interaction completed"


def test_collision_detection():
    """
    Test collision detection functionality.
    
    This tests the basic collision detection logic.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Test detection
    with patch('builtins.print') as mock_print:
        result = collision.detect()
        mock_print.assert_called_with("Collision detection performed")
        assert result == "Collision checked"


def test_game_state_management():
    """
    Test game state management functionality.
    
    This tests the basic state update logic.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    assert state._score == 0
    assert state._game_over == False
    assert state._round_number == 1
    
    # Test state update
    with patch('builtins.print') as mock_print:
        result = state.update()
        mock_print.assert_called_with("Round 2 started")
        assert result == "State updated to round 2"
        
        # Test that round number increments correctly
        assert state._round_number == 2
        
        # Test game over condition
        state._game_over = True
        with patch('builtins.print') as mock_print2:
            result = state.update()
            mock_print2.assert_called_with("Game over - no further state updates")
            assert result == "Game over - no further updates"
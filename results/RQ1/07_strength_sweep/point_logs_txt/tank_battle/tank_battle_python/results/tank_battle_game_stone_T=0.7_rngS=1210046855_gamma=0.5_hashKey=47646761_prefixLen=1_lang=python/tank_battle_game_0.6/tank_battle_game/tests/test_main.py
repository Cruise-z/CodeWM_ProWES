"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all core modules can be imported without errors
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of core components
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_functionality():
    """Test one small core rule functionality."""
    # Create instances of the core components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Test that tank movement works (should not raise an exception)
    try:
        tank.move()
        tank_fire_called = True
    except Exception:
        tank_fire_called = False
    
    # Test that projectile movement works (should not raise an exception)
    try:
        projectile.move()
        projectile_move_called = True
    except Exception:
        projectile_move_called = False
    
    # Test that collision detection works (should not raise an exception)
    try:
        collision.detect()
        collision_detect_called = True
    except Exception:
        collision_detect_called = False
    
    # Test that state update works (should not raise an exception)
    try:
        state.update()
        state_update_called = True
    except Exception:
        state_update_called = False
    
    # All core methods should be callable without exceptions
    assert tank_fire_called
    assert projectile_move_called
    assert collision_detect_called
    assert state_update_called
    
    # Test that state can be retrieved
    game_state = state.get_state()
    assert isinstance(game_state, dict)
    assert 'score' in game_state
    assert 'tank_health' in game_state
    assert 'projectile_count' in game_state
    assert 'round_number' in game_state
    assert 'game_over' in game_state


def test_game_run_method():
    """Test that the game run method executes without errors."""
    # Create a game instance
    game = Game()
    
    # Mock the component methods to avoid actual side effects
    with patch.object(game._tank, 'move') as mock_tank_move:
        with patch.object(game._tank, 'fire') as mock_tank_fire:
            with patch.object(game._projectile, 'move') as mock_projectile_move:
                with patch.object(game._projectile, 'interact') as mock_projectile_interact:
                    with patch.object(game._collision, 'detect') as mock_collision_detect:
                        with patch.object(game._state, 'update') as mock_state_update:
                            
                            # Call the run method
                            result = game.run()
                            
                            # Verify that all component methods were called
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_projectile_move.assert_called_once()
                            mock_projectile_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called_once()
                            
                            # Verify the return value
                            assert result == "Game is running"
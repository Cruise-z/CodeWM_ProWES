"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule_collision_detection_returns_boolean():
    """
    Test that the collision detection returns a boolean value.
    
    This tests one small core rule from the collision module.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_tank_movement_and_firing_methods_exist():
    """
    Test that the Tank class has the required methods.
    
    This ensures the domain entity has the expected interface.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that the required methods exist
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that the Projectile class has the required methods.
    
    This ensures the domain entity has the expected interface.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that the required methods exist
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_state_update_method_exists():
    """
    Test that the State class has the required method.
    
    This ensures the game state management has the expected interface.
    """
    # Create a state instance
    state = State()
    
    # Verify that the required method exists
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_executes_without_error():
    """
    Test that the Game's run method executes without raising an exception.
    
    This verifies the basic runtime wiring of the game loop.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")
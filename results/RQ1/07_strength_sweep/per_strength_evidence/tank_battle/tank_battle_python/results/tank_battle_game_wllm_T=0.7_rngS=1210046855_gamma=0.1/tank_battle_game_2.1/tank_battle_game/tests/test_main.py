"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing_methods_exist():
    """Test that the Tank class has movement and firing methods."""
    tank = Tank()
    
    # Verify that the required methods exist and are callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """Test that the Projectile class has movement and interaction methods."""
    projectile = Projectile()
    
    # Verify that the required methods exist and are callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection_method_exists():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    
    # Verify that the detect method exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management_methods_exist():
    """Test that the State class has all required methods."""
    state = State()
    
    # Verify that the required methods exist and are callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    assert hasattr(state, 'get_score')
    assert callable(getattr(state, 'get_score'))
    
    assert hasattr(state, 'get_round_number')
    assert callable(getattr(state, 'get_round_number'))
    
    assert hasattr(state, 'is_game_over')
    assert callable(getattr(state, 'is_game_over'))
    
    assert hasattr(state, 'set_game_over')
    assert callable(getattr(state, 'set_game_over'))
    
    assert hasattr(state, 'add_score')
    assert callable(getattr(state, 'add_score'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game once."""
    # This test verifies that the main components can be imported and
    # instantiated without errors, and that the basic game flow can be initiated
    
    # Import and instantiate all components
    game = Game()
    
    # Verify that we can call the run method without errors
    # (Note: since the actual implementations are stubs, this just tests
    # that the method calls don't raise exceptions)
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_core_rule_collision_detection_returns_boolean():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)
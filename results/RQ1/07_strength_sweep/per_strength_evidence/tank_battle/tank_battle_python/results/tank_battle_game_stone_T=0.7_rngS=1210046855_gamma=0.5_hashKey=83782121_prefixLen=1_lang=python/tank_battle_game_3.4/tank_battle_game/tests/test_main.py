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
    
    # Verify that all required components are properly initialized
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


def test_tank_movement_and_firing():
    """Test that tank movement and firing methods exist and are callable."""
    tank = Tank()
    
    # Verify that movement and firing methods exist and are callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that projectile movement and interaction methods exist and are callable."""
    projectile = Projectile()
    
    # Verify that movement and interaction methods exist and are callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that collision detection works with basic setup."""
    collision = Collision()
    
    # Verify that detect method exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that state management works with basic setup."""
    state = State()
    
    # Verify that update method exists and is callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game's initialization and run method."""
    # This test ensures the main entry point can be imported and used
    # without any import errors or runtime exceptions
    
    # Import and create a game instance
    game = Game()
    
    # Verify we can call the run method without exceptions
    # Note: This test doesn't actually execute the full game loop
    # since that would require a graphics framework or simulation
    try:
        # Call run method - this should not raise an exception
        game.run()
        # If we reach here, the basic wiring is working
        assert True
    except Exception as e:
        # If an exception occurs, fail the test
        pytest.fail(f"Basic runtime wiring failed with exception: {e}")


def test_simple_collision_detection():
    """Test simple collision detection functionality."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection - should return True since both are at (0, 0)
    result = collision.detect(tank, [projectile])
    
    # Verify collision was detected
    assert result is True
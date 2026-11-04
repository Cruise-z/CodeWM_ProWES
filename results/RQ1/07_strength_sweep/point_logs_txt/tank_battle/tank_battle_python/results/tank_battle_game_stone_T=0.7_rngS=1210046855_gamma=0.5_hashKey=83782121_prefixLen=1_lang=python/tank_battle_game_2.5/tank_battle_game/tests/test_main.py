"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    
    # The move method should not raise any exceptions
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_projectile_creation():
    """Test that Projectiles can be created with valid positions."""
    x, y = 10.0, 20.0
    projectile = Projectile(x, y)
    
    # Verify projectile is initialized with correct position
    assert projectile.get_position() == (x, y)


def test_collision_detection():
    """Test that Collision detection works with basic setup."""
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.set_position(0.0, 0.0)
    
    # Create a projectile at position (0, 0) - should collide
    projectile = Projectile(0.0, 0.0)
    
    # Verify collision detection works
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_state_management():
    """Test that State can be initialized and updated."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial state
    assert state.is_game_over() is False
    assert state.get_score() == 0
    
    # Update state
    state.update()
    
    # Check updated state
    assert state.get_score() == 10
    
    # Finalize state
    state.finalize()
    
    # Check final state
    assert state.is_game_over() is True


def test_runtime_wiring():
    """Test basic runtime wiring by running a simple game cycle."""
    # This test ensures that all components can be imported and instantiated
    # as expected in the runtime environment
    
    # Import and create each component
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify they're all the right types
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify we can call basic methods without error
    tank.move()
    projectile.move()
    collision.detect(projectile, tank)
    state.initialize()
    state.update()
    state.finalize()
    
    # Verify we can set firing state
    tank.set_firing_state(True)
    assert tank.should_fire() is True
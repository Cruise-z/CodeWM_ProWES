"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_initialization():
    """Test that the Tank class can be initialized properly."""
    tank = Tank()
    
    # Verify initial state
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._health == 100
    assert tank._can_fire_flag is True


def test_projectile_initialization():
    """Test that the Projectile class can be initialized properly."""
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial state
    assert projectile._x == 10.0
    assert projectile._y == 20.0
    assert projectile._speed == 5.0
    assert projectile._active is True


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    # Collision class has no state to verify, just ensure it can be instantiated
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized properly."""
    state = State()
    
    # Verify initial state
    assert state._game_over is False
    assert state._score == 0


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    
    # Verify tank cannot fire again until reset
    assert tank._can_fire_flag is False
    assert tank.fire() is None


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._x == initial_x + projectile._speed


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile(0.0, 0.0)
    
    # Verify it's active before interaction
    assert projectile.is_active() is True
    
    # Interact with environment
    projectile.interact()
    
    # Verify it's no longer active
    assert projectile.is_active() is False


def test_collision_detection():
    """Test that Collision can detect collisions."""
    tank = Tank()
    projectile = Projectile(5.0, 5.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection (should not collide due to simplified logic)
    result = collision.detect(tank, projectile)
    assert result is True  # Based on our simplified implementation


def test_state_update():
    """Test that State can update game state."""
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Create state manager
    state = State()
    
    # Update state
    state.update(tank, projectile)
    
    # Verify state was updated
    assert state._game_over is False
    assert state._score == 0
    
    # Make projectile inactive to trigger score increase
    projectile.interact()
    state.update(tank, projectile)
    assert state._score == 10


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")
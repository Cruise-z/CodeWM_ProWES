"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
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
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0)
    
    # Verify initial position
    pos = tank.get_position()
    assert pos == (10.0, 20.0)
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Verify new position
    pos = tank.get_position()
    assert pos == (15.0, 23.0)


def test_tank_firing():
    """Test tank firing functionality."""
    tank = Tank()
    
    # Initially tank should be able to fire
    assert tank.can_fire(current_time=0)
    
    # Fire the tank
    projectile = tank.fire(current_time=100)
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify tank cannot fire immediately after
    assert not tank.can_fire(current_time=101)
    
    # Verify tank can fire again after cooldown
    assert tank.can_fire(current_time=200)


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos == (0.0, 0.0)
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position (with default speed of 5.0)
    pos = projectile.get_position()
    assert pos == (5.0, 5.0)


def test_collision_detection():
    """Test collision detection between projectile and tank."""
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0)
    
    # Create a projectile at position (3, 4) - distance of 5 units
    projectile = Projectile(x=3.0, y=4.0)
    
    # Create collision detector
    collision = Collision()
    
    # Verify no collision since distance is exactly 5, which is less than threshold of 5
    # (threshold is 5, so we expect collision)
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_state_management():
    """Test basic game state management."""
    state = State(max_time=1000)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.get_current_time() == 0
    assert state.get_collision_count() == 0
    assert not state.should_end()
    
    # Update state
    state.update()
    assert state.get_current_time() == 1
    
    # Update collision
    state.update_collision()
    assert state.get_collision_count() == 1
    
    # Finalize state
    state.finalize()
    # Should not raise any exceptions


def test_runtime_wiring():
    """Test that all components can be imported and used together."""
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all instances were created
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify they can be used together
    # This verifies the wiring works at runtime
    assert game._tank is tank
    assert game._projectile is None
    assert game._collision is collision
    assert game._state is state
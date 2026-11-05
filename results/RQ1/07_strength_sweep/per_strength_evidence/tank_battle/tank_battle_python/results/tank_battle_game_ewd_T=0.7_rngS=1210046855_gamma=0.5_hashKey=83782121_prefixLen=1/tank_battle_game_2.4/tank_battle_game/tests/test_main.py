"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works and validates
one small core rule of the game.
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
    
    # Check that all required components are properly initialized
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
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == (0.0, 0.0)
    
    # Tank should not be able to fire immediately after
    assert not tank.can_fire(current_time=101)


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
    tank = Tank(x=10.0, y=10.0)
    projectile = Projectile(x=12.0, y=12.0)  # Within 5 unit radius
    
    collision = Collision()
    
    # Should detect collision since distance is sqrt(8) ≈ 2.83 < 5
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State(max_rounds=100)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.get_current_round() == 0
    assert state.get_winner() is None
    
    # Update state
    state.update()
    
    # Verify updated state
    assert state.get_current_round() == 1
    
    # Finalize state
    state.finalize()
    
    # Verify final state (no changes expected for this simple implementation)
    assert state.get_current_round() == 1


def test_runtime_wiring():
    """Test that all components can be imported and work together."""
    # This test ensures that all modules can be imported without errors
    # and basic interactions work as expected
    
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all instantiated correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
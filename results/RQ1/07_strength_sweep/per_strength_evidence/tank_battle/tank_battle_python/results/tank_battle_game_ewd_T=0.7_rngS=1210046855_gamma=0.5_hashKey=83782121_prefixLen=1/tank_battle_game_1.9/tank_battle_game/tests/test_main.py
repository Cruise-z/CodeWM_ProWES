"""
Protocol test for the tank battle game.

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
    
    # Verify all components are properly initialized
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
    
    # Verify cooldown prevents immediate firing
    assert not tank.can_fire(current_time=101)
    
    # After cooldown, tank should be able to fire again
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
    # Create a tank and projectile at known positions
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance of 5 units
    
    # Create collision detector with detection radius of 10 units
    collision = Collision(detection_radius=10.0)
    
    # Verify collision is detected
    assert collision.detect(projectile, tank)
    
    # Move projectile further away
    projectile.move(dx=10.0, dy=10.0)
    
    # Verify no collision now
    assert not collision.detect(projectile, tank)


def test_game_state_management():
    """Test basic game state management."""
    state = State(max_rounds=100)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.get_current_round() == 0
    assert not state.is_game_over()
    
    # Update state
    state.update()
    
    # Verify round counter incremented
    assert state.get_current_round() == 1
    
    # Update until max rounds
    for _ in range(99):
        state.update()
    
    # Verify game should end
    assert state.should_end()
    
    # Verify game over flag is set
    assert state.is_game_over()


def test_runtime_wiring():
    """Test that all components can be imported and used together."""
    # Import all required components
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
    
    # Verify all instances are created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify game components are properly linked
    assert game._tank is tank
    assert game._projectile is None
    assert game._collision is collision
    assert game._state is state
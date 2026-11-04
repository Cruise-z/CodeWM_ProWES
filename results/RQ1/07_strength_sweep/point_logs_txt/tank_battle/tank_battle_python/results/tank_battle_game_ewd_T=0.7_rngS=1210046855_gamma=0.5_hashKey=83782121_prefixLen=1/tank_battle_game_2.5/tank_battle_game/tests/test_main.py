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
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are properly initialized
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
    
    # Move tank
    tank.move(dx=5.0, dy=3.0)
    
    # Verify new position
    pos = tank.get_position()
    assert pos == (15.0, 23.0)


def test_tank_firing():
    """Test tank firing functionality."""
    tank = Tank()
    
    # Initially should be able to fire
    assert tank.can_fire(current_time=0)
    
    # Fire projectile
    projectile = tank.fire(current_time=0)
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify cooldown prevents immediate firing
    assert not tank.can_fire(current_time=50)
    
    # After cooldown, should be able to fire again
    assert tank.can_fire(current_time=100)


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos == (0.0, 0.0)
    
    # Move projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position (with default speed of 5.0)
    pos = projectile.get_position()
    assert pos == (5.0, 5.0)


def test_collision_detection():
    """Test collision detection between projectile and tank."""
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0)
    
    # Create a projectile at position (3, 4)
    projectile = Projectile(x=3.0, y=4.0)
    
    # Create collision detector
    collision = Collision()
    
    # Verify no collision when far apart
    assert not collision.detect(projectile, tank)
    
    # Move projectile closer
    projectile.move(dx=-1.0, dy=-1.0)  # Now at (2, 3)
    
    # Verify collision when close enough (distance = 5, threshold = 5)
    assert collision.detect(projectile, tank)
    
    # Move projectile further away
    projectile.move(dx=-1.0, dy=-1.0)  # Now at (1, 2)
    
    # Verify no collision
    assert not collision.detect(projectile, tank)


def test_game_state_management():
    """Test basic game state management."""
    state = State(max_time=100, max_projectiles=10)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.get_current_time() == 0
    assert state.get_projectile_count() == 0
    assert not state.is_game_over()
    assert state.get_winner() is None
    
    # Update state
    state.update()
    assert state.get_current_time() == 1
    
    # Increment projectile count
    state.increment_projectile_count()
    assert state.get_projectile_count() == 1
    
    # Decrement projectile count
    state.decrement_projectile_count()
    assert state.get_projectile_count() == 0
    
    # Verify game doesn't end early
    assert not state.should_end()
    
    # Simulate game ending conditions
    state._current_time = 1000  # Exceed max time
    assert state.should_end()
    assert state.is_game_over()
    assert state.get_winner() == "Time Limit Reached"


def test_runtime_wiring():
    """Test that all components can be imported and instantiated correctly."""
    # Import and create each component individually to ensure proper wiring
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
    
    # Verify all instances were created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Store initial position
    initial_x, initial_y = tank.x, tank.y
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Check that position has changed correctly
    assert tank.x == initial_x + 5.0
    assert tank.y == initial_y + 3.0


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created and tank cannot fire again
    assert isinstance(projectile, Projectile)
    assert not tank.can_fire()
    
    # Reset firing capability
    tank.reset_firing()
    assert tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, speed=2.0)
    
    # Store initial position
    initial_x, initial_y = projectile.x, projectile.y
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Check that position has changed correctly
    assert projectile.x == initial_x + 1.0 * projectile.speed
    assert projectile.y == initial_y + 1.0 * projectile.speed


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance = 5.0
    
    # Create collision detector with threshold of 10.0
    collision = Collision(threshold=10.0)
    
    # Check that collision is detected (distance 5.0 < threshold 10.0)
    assert collision.detect(tank, projectile)
    
    # Move projectile further away
    projectile.x = 0.0
    projectile.y = 15.0  # Distance = 15.0 > threshold 10.0
    
    # Check that collision is not detected
    assert not collision.detect(tank, projectile)


def test_game_state_management():
    """Test that the State class manages game state properly."""
    state = State(max_rounds=10, win_condition="kill")
    
    # Initialize state
    state.initialize()
    
    # Check initial state
    assert state.current_round == 0
    assert not state.game_over
    assert state.winner is None
    
    # Update state
    tank = Tank(health=100)
    projectile = Projectile()
    
    state.update(tank, projectile)
    
    # Check that round counter increased
    assert state.current_round == 1
    
    # Check that game is still running
    assert not state.game_over


def test_game_runtime_wiring():
    """Test that all game components work together as expected."""
    # Create game instance
    game = Game()
    
    # Verify all components exist
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Test that we can call methods on components
    # This verifies the wiring between modules
    game.tank.move(dx=1.0, dy=1.0)
    assert game.tank.x == 1.0
    assert game.tank.y == 1.0
    
    # Fire a projectile
    projectile = game.tank.fire()
    assert projectile is not None
    assert not game.tank.can_fire()
    
    # Reset firing capability
    game.tank.reset_firing()
    assert game.tank.can_fire()
    
    # Test projectile movement
    projectile.move(dx=1.0, dy=1.0)
    assert projectile.x == 1.0
    assert projectile.y == 1.0
    
    # Test collision detection
    tank = Tank(x=0.0, y=0.0)
    result = game.collision.detect(tank, projectile)
    assert isinstance(result, bool)
    
    # Test state initialization
    game.state.initialize()
    assert game.state.current_round == 0
    assert not game.state.game_over
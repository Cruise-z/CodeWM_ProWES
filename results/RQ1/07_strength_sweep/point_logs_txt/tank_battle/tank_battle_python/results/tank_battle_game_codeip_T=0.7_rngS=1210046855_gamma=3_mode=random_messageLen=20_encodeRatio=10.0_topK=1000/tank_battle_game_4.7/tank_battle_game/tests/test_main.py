"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile correctly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank can't fire again
    assert isinstance(projectile, Projectile)
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile moves correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed according to velocity
    assert projectile.get_position()[0] == initial_x + 5.0
    assert projectile.get_position()[1] == initial_y + 0.0


def test_collision_detection():
    """Test that the Collision system detects boundary collisions."""
    collision = Collision()
    projectile = Projectile(101.0, 50.0)  # Outside boundary
    
    # Verify collision is detected
    assert collision.detect(projectile) is True


def test_state_update():
    """Test that the State updates correctly after an event."""
    state = State()
    
    # Store initial state
    initial_data = state.get_data()
    
    # Update state
    state.update()
    
    # Verify state has been updated
    updated_data = state.get_data()
    assert updated_data["score"] == initial_data["score"] + 10
    assert updated_data["lives"] == initial_data["lives"] - 1
    assert updated_data["game_over"] == (updated_data["lives"] <= 0)


def test_runtime_wiring():
    """Test the basic runtime wiring of the game components."""
    # This test ensures that all modules can be imported and connected
    # as expected by the protocol specification
    
    # Import and instantiate all components
    game = Game()
    
    # Verify we can call methods without errors
    # Note: run() is not tested here as it contains actual game loop logic
    # but we verify the components are properly wired
    assert game.tank is not None
    assert game.projectile is None
    assert game.collision is not None
    assert game.state is not None
    
    # Test tank functionality
    tank = Tank()
    assert tank.can_fire() is True
    projectile = tank.fire()
    assert projectile is not None
    assert tank.can_fire() is False
    
    # Test projectile functionality
    assert isinstance(projectile, Projectile)
    pos = projectile.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Test collision detection
    collision = Collision()
    assert isinstance(collision, Collision)
    
    # Test state management
    state = State()
    assert isinstance(state, State)
    data = state.get_data()
    assert isinstance(data, dict)
    assert "score" in data
    assert "lives" in data
    assert "level" in data
    assert "game_over" in data
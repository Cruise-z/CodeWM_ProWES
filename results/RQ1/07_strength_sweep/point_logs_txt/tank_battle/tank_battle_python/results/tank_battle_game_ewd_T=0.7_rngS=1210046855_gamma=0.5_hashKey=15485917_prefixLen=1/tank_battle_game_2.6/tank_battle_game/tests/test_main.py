"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify that the position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify that the position has changed
    assert projectile.x != initial_x or projectile.y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection returns expected type
    result = collision.detect()
    assert result is None or isinstance(result, bool)


def test_state_update():
    """Test that the State class can update based on events."""
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_health = state.health
    initial_game_over = state.game_over
    
    # Update state with no collision
    state.update(False)
    
    # Verify state changes appropriately
    assert state.score == initial_score  # No change when no collision
    assert state.health == initial_health  # No change when no collision
    assert state.game_over == initial_game_over  # No change when no collision


def test_game_run_integration():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_basic_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # Create all components individually
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are accessible through the game
    assert game.tank is tank
    assert game.projectile is projectile
    assert game.collision is collision
    assert game.state is state
    
    # Verify component instantiation
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
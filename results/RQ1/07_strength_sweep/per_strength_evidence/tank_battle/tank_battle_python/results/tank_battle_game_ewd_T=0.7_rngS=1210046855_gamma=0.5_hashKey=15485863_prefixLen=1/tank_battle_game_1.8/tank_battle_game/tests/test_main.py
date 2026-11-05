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
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed (simple movement logic)
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, velocity_x=1.0, velocity_y=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(delta_time=1.0)
    
    # Verify position changed based on velocity
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    
    # Test non-colliding rectangles
    pos1 = (0.0, 0.0)
    size1 = (1.0, 1.0)
    pos2 = (2.0, 2.0)
    size2 = (1.0, 1.0)
    
    result = collision.detect(pos1, size1, pos2, size2)
    assert result is False
    
    # Test colliding rectangles
    pos1 = (0.0, 0.0)
    size1 = (2.0, 2.0)
    pos2 = (1.0, 1.0)
    size2 = (2.0, 2.0)
    
    result = collision.detect(pos1, size1, pos2, size2)
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update state with a hit event
    state.update(event="hit", damage=20)
    
    # Verify health decreased
    updated_state = state.get_state()
    assert updated_state["health"] == initial_state["health"] - 20
    
    # Update state with destroyed event
    state.update(event="destroyed", points=100)
    
    # Verify score increased
    updated_state = state.get_state()
    assert updated_state["score"] == initial_state["score"] + 100


def test_runtime_wiring():
    """Test basic runtime wiring by creating a game instance and calling run method."""
    game = Game()
    
    # This should not raise any exceptions
    # Note: run() doesn't actually enter an infinite loop in this simplified version
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")
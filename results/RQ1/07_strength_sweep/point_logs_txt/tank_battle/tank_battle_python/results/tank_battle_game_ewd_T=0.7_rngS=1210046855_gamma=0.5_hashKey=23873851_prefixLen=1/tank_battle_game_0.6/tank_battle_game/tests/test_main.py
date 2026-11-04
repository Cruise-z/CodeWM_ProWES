"""
Protocol-level test for the tank battle game.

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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(1.0, 2.0))
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Position should remain unchanged in this simple implementation
    assert tank.position == (1.0, 2.0)


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Store initial position
    initial_position = projectile.position
    
    # Call move method
    projectile.move()
    
    # Position should have updated based on velocity
    expected_position = (initial_position[0] + 1.0, initial_position[1] + 1.0)
    assert projectile.position == expected_position


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    
    collision = Collision()
    
    # Check collision detection - should return True due to distance < threshold
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    
    # Update state
    state.update()
    
    # State should remain unchanged since no conditions were met
    updated_state = state.get_state()
    assert updated_state == initial_state


def test_state_increment_score():
    """Test that the State class can increment score."""
    state = State()
    
    # Increment score
    state.increment_score(100)
    
    # Verify score was incremented
    assert state.get_state()["score"] == 100


def test_state_reduce_health():
    """Test that the State class can reduce health."""
    state = State()
    
    # Reduce health
    state.reduce_health(25)
    
    # Verify health was reduced
    assert state.get_state()["health"] == 75


def test_runtime_wiring():
    """Test basic runtime wiring by running the game components."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are accessible through game
    assert game.tank is tank
    assert game.projectile is projectile
    assert game.collision is collision
    assert game.state is state
    
    # Verify methods can be called without error
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect(tank, projectile)
    state.update()
    
    # Verify state can be accessed
    game.state.get_state()
    
    # Verify the game can be instantiated
    assert isinstance(game, Game)
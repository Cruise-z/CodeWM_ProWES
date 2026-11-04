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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify position changed as expected
    assert tank._x == initial_x + 2.0 * 0.1
    assert tank._y == initial_y + 2.0 * 0.1


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify position changed as expected
    assert projectile._x == initial_x + 3.0 * 0.1
    assert projectile._y == initial_y + 3.0 * 0.1


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True
    
    # Test no collision when objects are too far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    
    # Update state with a collision event
    state.update(event="collision")
    
    # Check that score increased
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with game over event
    state.update(event="game_over", winner="Player 1")
    
    # Check that game is marked as over and winner is set
    final_state = state.get_state()
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player 1"


def test_runtime_wiring():
    """Test that all components can work together in the game loop."""
    # Create game instance
    game = Game()
    
    # Verify we can call methods without errors
    # These should not raise exceptions
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    game._collision.detect((0.0, 0.0), (1.0, 1.0))
    game._state.update()
    
    # Verify that the state was updated after an event
    game._state.update(event="collision")
    current_state = game._state.get_state()
    assert current_state["score"] == 10
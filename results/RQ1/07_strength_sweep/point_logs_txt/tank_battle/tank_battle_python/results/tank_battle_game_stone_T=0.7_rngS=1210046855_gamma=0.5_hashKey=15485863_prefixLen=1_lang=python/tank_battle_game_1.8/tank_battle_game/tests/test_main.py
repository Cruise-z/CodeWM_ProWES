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
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed as expected
    assert projectile.x == initial_x + 0.1
    assert projectile.y == initial_y + 0.1


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_radius=1.0)
    assert result is True
    
    # Test no collision when objects are too far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_radius=1.0)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    
    # Update state with a collision event
    state.update(event="collision")
    
    # Check that score increased
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with game over event
    state.update(event="game_over", winner="Player1")
    
    # Check that game is over and winner is set
    final_state = state.get_state()
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player1"


def test_runtime_wiring():
    """Test that the main components work together as expected."""
    # Create game instance
    game = Game()
    
    # Verify that we can call methods on components without errors
    # These should not raise exceptions
    game.tank.move()
    game.tank.fire()
    game.projectile.move()
    game.projectile.interact()
    game.collision.detect((0.0, 0.0), (0.5, 0.5))
    game.state.update()
    
    # Verify that the state was updated after an event
    game.state.update(event="collision")
    current_state = game.state.get_state()
    assert current_state["score"] == 10
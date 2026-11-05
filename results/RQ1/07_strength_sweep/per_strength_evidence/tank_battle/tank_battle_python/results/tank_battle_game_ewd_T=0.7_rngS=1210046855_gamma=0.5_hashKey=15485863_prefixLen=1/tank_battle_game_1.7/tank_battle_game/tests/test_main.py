"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Check that firing returns expected result
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Check that position has changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    
    # Interact with environment
    result = projectile.interact()
    
    # Check that interaction returns expected result
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test non-colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(1.0, 1.0),
        obj2_pos=(2.0, 2.0),
        obj2_size=(1.0, 1.0)
    )
    assert result is False
    
    # Test colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(2.0, 2.0),
        obj2_pos=(1.0, 1.0),
        obj2_size=(2.0, 2.0)
    )
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State(score=0, round_number=1, game_over=False)
    
    # Update with a projectile hit event
    state.update({'type': 'projectile_hit'})
    
    # Check that score increased
    assert state.score == 10
    
    # Update with a round complete event
    state.update({'type': 'round_complete'})
    
    # Check that round number increased
    assert state.round_number == 2


def test_game_run_integration():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        assert False, "Game.run() should not raise exceptions"
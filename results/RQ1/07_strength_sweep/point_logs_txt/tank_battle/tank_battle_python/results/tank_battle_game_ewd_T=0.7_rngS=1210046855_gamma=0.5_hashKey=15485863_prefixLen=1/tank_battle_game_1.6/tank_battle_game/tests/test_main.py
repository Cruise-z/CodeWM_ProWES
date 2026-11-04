"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_tank_firing():
    """Test that the Tank class can fire without errors."""
    tank = Tank()
    
    # Fire the tank and verify return value
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed as expected
    assert projectile.x == initial_x + 0.1
    assert projectile.y == initial_y + 0.1


def test_projectile_interaction():
    """Test that the Projectile class can interact without errors."""
    projectile = Projectile()
    
    # Interact with the environment and verify return value
    result = projectile.interact()
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that the Collision class can detect collisions without errors."""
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


def test_state_update():
    """Test that the State class can update without errors."""
    state = State(score=0, health=100, game_over=False)
    
    # Update state with a hit event
    event = {'type': 'hit', 'damage': 20, 'points': 50}
    state.update(event)
    
    # Verify state was updated correctly
    assert state.score == 50
    assert state.health == 80
    assert state.game_over is False


def test_state_reset():
    """Test that the State class can reset without errors."""
    state = State(score=100, health=50, game_over=True)
    
    # Reset the state
    state.reset()
    
    # Verify state was reset correctly
    assert state.score == 0
    assert state.health == 100
    assert state.game_over is False


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # Run the game once and verify it doesn't raise an exception
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")
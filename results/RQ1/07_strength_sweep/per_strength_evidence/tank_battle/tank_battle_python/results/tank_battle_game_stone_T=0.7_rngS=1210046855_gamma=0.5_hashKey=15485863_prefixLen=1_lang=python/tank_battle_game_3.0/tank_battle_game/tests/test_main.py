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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=5.0, y=5.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 5.0
    assert projectile.direction == 0.0


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = projectile.x
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile.x > initial_x


def test_collision_detection():
    """Test that collision detection works correctly."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)
    
    collision = Collision()
    
    # Test collision (should be True due to distance < 1.0)
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test that the State can be updated."""
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_round = state.round
    
    # Create a dummy tank and projectile
    tank = Tank()
    projectile = Projectile(x=10.0, y=10.0)
    
    # Update state
    state.update(tank, projectile)
    
    # Verify state was updated
    assert state.score > initial_score
    assert state.round == initial_round


def test_game_run_integration():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        # We'll just run a few iterations to verify no errors
        for _ in range(3):
            game.run()
        assert True  # If we reach here, no exceptions were raised
    except Exception as e:
        pytest.fail(f"Game run failed with exception: {e}")